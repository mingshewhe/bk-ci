package com.tencent.devops.process.constant

/**
 * PAC：YAML 转换、代码库交互
 *
 * 本领域号段：2150400~2150499，用完后按 ProcessMessageCode 中的号段表追加
 * 对应文案：support-files/i18n/process/pac/message_xx.properties
 */
object PacMessageCode {
    // PAC配置文件解析失败
    const val ERROR_PAC_CONFIG_PARSE_FAILED = "2150400"

    // 无法为YAML提交人[{0}]开通流水线权限
    const val ERROR_YAML_SYNC_GRANT_PERMISSION_FAILED = "2150401"

    // 代码库授权人[{0}]无流水线编辑或创建权限
    const val ERROR_YAML_SYNC_AUTHORIZER_NO_PERMISSION = "2150402"

    // PAC配置文件[{0}]在提交[{1}]中不存在
    const val ERROR_PAC_CONFIG_FILE_NOT_FOUND = "2150403"

    // PAC配置已生效,流水线组名称刷新失败
    const val ERROR_PAC_CONFIG_VIEW_UPDATE_FAILED = "2150404"

    // PAC配置文件[{0}]创建成功
    const val BK_PAC_CONFIG_CREATE_SUCCESS = "bkPacConfigCreateSuccess"

    // PAC配置文件[{0}]更新成功
    const val BK_PAC_CONFIG_UPDATE_SUCCESS = "bkPacConfigUpdateSuccess"

    // PAC配置文件[{0}]已删除,恢复默认配置
    const val BK_PAC_CONFIG_DELETE_SUCCESS = "bkPacConfigDeleteSuccess"

    // PAC配置文件[{0}]创建失败
    const val BK_PAC_CONFIG_CREATE_FAILED = "bkPacConfigCreateFailed"

    // PAC配置文件[{0}]更新失败
    const val BK_PAC_CONFIG_UPDATE_FAILED = "bkPacConfigUpdateFailed"

    // PAC配置文件[{0}]删除失败
    const val BK_PAC_CONFIG_DELETE_FAILED = "bkPacConfigDeleteFailed"
}
