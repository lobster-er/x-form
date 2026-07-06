/*
 x-form 表单工程数据库脚本
 目标库：x_form  字符集：utf8mb4
 执行：docker exec -i mysql mysql -uroot -p123456 < x-form.sql
*/

CREATE DATABASE IF NOT EXISTS `x_form` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE `x_form`;

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- 表单定义表
-- ----------------------------
DROP TABLE IF EXISTS `form`;
CREATE TABLE `form` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT COMMENT '主键',
  `form_id` varchar(32) NOT NULL DEFAULT '' COMMENT '表单业务ID（分享码）',
  `title` varchar(128) NOT NULL DEFAULT '' COMMENT '表单标题',
  `description` varchar(512) NOT NULL DEFAULT '' COMMENT '表单描述',
  `fields_json` text NOT NULL COMMENT '字段定义JSON',
  `status` tinyint NOT NULL DEFAULT 0 COMMENT '状态：0草稿 1已发布 2已关闭',
  `create_time` datetime NOT NULL COMMENT '创建时间',
  `update_time` datetime NOT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_form_id` (`form_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='表单定义';

-- ----------------------------
-- 用户提交记录表
-- ----------------------------
DROP TABLE IF EXISTS `form_submission`;
CREATE TABLE `form_submission` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT COMMENT '主键',
  `submission_id` varchar(32) NOT NULL DEFAULT '' COMMENT '提交业务ID',
  `form_id` varchar(32) NOT NULL DEFAULT '' COMMENT '关联表单ID',
  `submitter_name` varchar(64) NOT NULL DEFAULT '' COMMENT '填写人',
  `data_json` text NOT NULL COMMENT '答案JSON',
  `create_time` datetime NOT NULL COMMENT '提交时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_submission_id` (`submission_id`),
  KEY `idx_form_id` (`form_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='表单提交记录';

SET FOREIGN_KEY_CHECKS = 1;
