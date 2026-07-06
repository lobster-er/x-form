/* ==========================================================================
   X-Form 共享前端脚本 - API 客户端 + 通用工具
   ========================================================================== */

/** 令牌存储 key */
const TOKEN_KEY = 'x_admin_token';

const API = (function () {
  'use strict';

  function getToken() { return localStorage.getItem(TOKEN_KEY) || ''; }
  function setToken(t) { localStorage.setItem(TOKEN_KEY, t); }
  function clearToken() { localStorage.removeItem(TOKEN_KEY); }
  function hasToken() { return !!getToken(); }

  function redirectLogin() {
    clearToken();
    if (!/\/admin\/login\.html/.test(location.pathname)) {
      location.href = '/admin/login.html';
    }
  }

  async function request(method, path, body) {
    const opts = { method, headers: {} };
    // 管理端接口自动注入令牌
    if (path.indexOf('/api/admin/') === 0) {
      const token = getToken();
      if (!token) { redirectLogin(); throw new Error('未登录'); }
      opts.headers['X-Admin-Token'] = token;
    }
    if (body !== undefined && body !== null) {
      opts.headers['Content-Type'] = 'application/json;charset=UTF-8';
      opts.body = JSON.stringify(body);
    }
    let resp;
    try {
      resp = await fetch(path, opts);
    } catch (e) {
      throw new Error('网络请求失败，请检查服务是否可用');
    }
    let json;
    try { json = await resp.json(); }
    catch (e) { throw new Error('服务返回格式异常'); }
    // 令牌无效 → 跳登录
    if (json.code === '0007') { redirectLogin(); throw new Error(json.info || '令牌无效'); }
    return json;
  }

  return {
    getToken, setToken, clearToken, hasToken, redirectLogin,
    get: (p) => request('GET', p),
    post: (p, b) => request('POST', p, b),
    /** 判断响应是否成功 */
    ok: (r) => r && r.code === '0000',
  };
})();

/** Toast 提示 */
const Toast = (function () {
  function ensureWrap() {
    let w = document.querySelector('.toast-wrap');
    if (!w) {
      w = document.createElement('div');
      w.className = 'toast-wrap';
      document.body.appendChild(w);
    }
    return w;
  }
  function show(msg, type) {
    type = type || 'info';
    const icons = { success: '✓', error: '✕', info: 'i' };
    const el = document.createElement('div');
    el.className = 'toast ' + type;
    el.innerHTML = '<span class="icon">' + (icons[type] || 'i') + '</span><span>' + escapeHtml(msg) + '</span>';
    ensureWrap().appendChild(el);
    setTimeout(function () {
      el.style.transition = 'opacity .3s, transform .3s';
      el.style.opacity = '0';
      el.style.transform = 'translateX(20px)';
      setTimeout(() => el.remove(), 300);
    }, 2600);
  }
  return {
    success: (m) => show(m, 'success'),
    error: (m) => show(m, 'error'),
    info: (m) => show(m, 'info'),
  };
})();

/** 模态框辅助 */
const Modal = (function () {
  function open(opts) {
    const mask = document.createElement('div');
    mask.className = 'modal-mask show';
    const modal = document.createElement('div');
    modal.className = 'modal';
    let html = '<div class="modal-header"><h3>' + escapeHtml(opts.title || '') + '</h3><button class="modal-close">×</button></div>';
    html += '<div class="modal-body">' + (opts.body || '') + '</div>';
    if (opts.footer !== false) {
      html += '<div class="modal-footer">' + (opts.footer || '') + '</div>';
    }
    modal.innerHTML = html;
    mask.appendChild(modal);
    document.body.appendChild(mask);
    const close = () => { mask.remove(); if (opts.onClose) opts.onClose(); };
    mask.querySelector('.modal-close').onclick = close;
    mask.addEventListener('click', (e) => { if (e.target === mask) close(); });
    if (opts.onReady) opts.onReady(modal, close);
    return { mask, modal, close };
  }
  function confirm(opts) {
    return open({
      title: opts.title || '确认',
      body: '<p style="font-size:14px;line-height:1.7;color:var(--text-secondary)">' + escapeHtml(opts.message || '') + '</p>',
      footer: '<button class="btn btn-outline modal-cancel">取消</button><button class="btn btn-primary modal-ok">' + escapeHtml(opts.okText || '确定') + '</button>',
      onReady: (modal, close) => {
        modal.querySelector('.modal-cancel').onclick = close;
        modal.querySelector('.modal-ok').onclick = async () => {
          const btn = modal.querySelector('.modal-ok');
          btn.disabled = true; btn.textContent = '处理中…';
          try { await opts.onOk(); close(); }
          catch (e) { btn.disabled = false; btn.textContent = opts.okText || '确定'; Toast.error(e.message || '操作失败'); }
        };
      }
    });
  }
  return { open, confirm };
})();

/** HTML 转义 */
function escapeHtml(s) {
  if (s === null || s === undefined) return '';
  return String(s)
    .replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;')
    .replace(/"/g, '&quot;').replace(/'/g, '&#39;');
}

/** 获取 URL 查询参数 */
function getQuery(name) {
  const m = new RegExp('[?&]' + name + '=([^&#]*)').exec(location.search);
  return m ? decodeURIComponent(m[1].replace(/\+/g, ' ')) : '';
}

/** 复制文本到剪贴板 */
async function copyText(text) {
  try {
    await navigator.clipboard.writeText(text);
    return true;
  } catch (e) {
    // 降级方案
    const ta = document.createElement('textarea');
    ta.value = text;
    ta.style.position = 'fixed';
    ta.style.opacity = '0';
    document.body.appendChild(ta);
    ta.select();
    let ok = false;
    try { ok = document.execCommand('copy'); } catch (e2) { ok = false; }
    ta.remove();
    return ok;
  }
}

/** 状态 → 徽章 class */
function statusBadgeClass(status) {
  if (status === 1) return 'badge-published';
  if (status === 2) return 'badge-closed';
  return 'badge-draft';
}

/** 字段类型 → 中文标签 */
const FIELD_TYPES = {
  text: '单行文本',
  textarea: '多行文本',
  number: '数字',
  radio: '单选',
  checkbox: '多选',
  select: '下拉选择',
  date: '日期',
};
const FIELD_TYPE_OPTIONS = [
  { value: 'text', label: '单行文本' },
  { value: 'textarea', label: '多行文本' },
  { value: 'number', label: '数字' },
  { value: 'radio', label: '单选' },
  { value: 'checkbox', label: '多选' },
  { value: 'select', label: '下拉选择' },
  { value: 'date', label: '日期' },
];
const OPTION_TYPES = ['radio', 'checkbox', 'select'];

/** 渲染字段值（提交详情展示用） */
function renderFieldValue(value) {
  if (value === null || value === undefined || value === '') return '<span class="text-muted">—</span>';
  if (Array.isArray(value)) return escapeHtml(value.join('、'));
  return escapeHtml(String(value));
}
