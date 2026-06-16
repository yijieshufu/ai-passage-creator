// @ts-ignore
/* eslint-disable */
import request from '@/request'

/** 保存 API Key 配置 POST /config/save */
export async function saveApiConfig(
  body: Record<string, string>,
  options?: { [key: string]: any }
) {
  return request<API.BaseResponseBoolean>('/config/save', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    data: body,
    ...(options || {}),
  })
}

/** 获取 API Key 配置列表 GET /config/list */
export async function getApiConfigList(options?: { [key: string]: any }) {
  return request<API.BaseResponseRecordString>('/config/list', {
    method: 'GET',
    ...(options || {}),
  })
}
