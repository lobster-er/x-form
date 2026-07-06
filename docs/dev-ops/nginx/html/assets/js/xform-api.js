/* ==========================================================================
   X-Form 业务接口封装层
   --------------------------------------------------------------------------
   依赖：api.js（提供 API.get / API.post / API.ok 等基础设施）
   说明：
   - 收口全部后端接口路径，页面只调用 XFormAPI.xxx.yyy()，不再硬编码 URL
   - admin.* 接口经 API.get/post 自动注入 X-Admin-Token，令牌无效(0007)自动跳登录
   - user.* 接口无鉴权
   - 所有方法返回完整 Response 对象 {code, info, data}，调用方用 API.ok(r) 判断
   - verifyToken 为登录页专用：用指定 token 探测，不持久化、不跳转，返回 boolean
   ========================================================================== */

const XFormAPI = (function () {
  'use strict';

  /** 简单 URL 查询参数拼接（自动 encodeURIComponent） */
  function qs(params) {
    const parts = [];
    for (const k in params) {
      if (Object.prototype.hasOwnProperty.call(params, k) && params[k] !== undefined && params[k] !== null) {
        parts.push(encodeURIComponent(k) + '=' + encodeURIComponent(params[k]));
      }
    }
    return parts.length ? ('?' + parts.join('&')) : '';
  }

  /** 管理端 - 表单接口（/api/admin/form） */
  const form = {
    /** 表单列表（分页） */
    list: (page, size) => API.get('/api/admin/form/list' + qs({ page: page || 1, size: size || 10 })),
    /** 表单详情 */
    detail: (formId) => API.get('/api/admin/form/detail' + qs({ formId: formId })),
    /** 创建表单 payload: {title, description, fields[]} */
    create: (payload) => API.post('/api/admin/form/create', payload),
    /** 更新表单 payload: {formId, title, description, fields[]} */
    update: (payload) => API.post('/api/admin/form/update', payload),
    /** 发布表单 */
    publish: (formId) => API.post('/api/admin/form/publish' + qs({ formId: formId })),
    /** 关闭表单 */
    close: (formId) => API.post('/api/admin/form/close' + qs({ formId: formId })),
  };

  /** 管理端 - 提交记录接口（/api/admin/form/submission） */
  const submission = {
    /** 表单的提交记录列表（分页） */
    list: (formId, page, size) =>
      API.get('/api/admin/form/submission/list' + qs({ formId: formId, page: page || 1, size: size || 10 })),
    /** 单条提交记录详情（用于深链接/刷新单条，列表页可直接用内存数据无需调用） */
    detail: (submissionId) =>
      API.get('/api/admin/form/submission/detail' + qs({ submissionId: submissionId })),
  };

  /**
   * 令牌校验（登录页专用）
   * 用指定 token 探测后端，不写入 localStorage、不触发跳转
   * @returns {Promise<boolean>} true=令牌有效
   */
  async function verifyToken(token) {
    if (!token) return false;
    try {
      const resp = await fetch('/api/admin/form/list?page=1&size=1', {
        headers: { 'X-Admin-Token': token }
      });
      const json = await resp.json();
      // 0007 = 令牌无效；其余（含 0000 成功、0001 服务错误等）视为令牌本身被接受
      return json.code !== '0007';
    } catch (e) {
      return false;
    }
  }

  const admin = { form, submission, verifyToken };

  /** 用户端接口（/api/form，无鉴权） */
  const user = {
    /** 获取已发布表单信息 */
    formInfo: (formId) => API.get('/api/form/info' + qs({ formId: formId })),
    /** 提交表单 */
    submit: (formId, submitterName, data) =>
      API.post('/api/form/submit', { formId: formId, submitterName: submitterName, data: data }),
  };

  return { admin, user };
})();
