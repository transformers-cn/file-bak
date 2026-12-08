export const environment = {
  production: false,
  /**
   * API 基础地址。
   * dev 模式下通过 proxy.config.json 将 /api 代理到 http://localhost:8080，
   * 因此这里使用相对路径 '/api' 即可（也可改为完整地址直连后端）。
   */
  apiBaseUrl: '/api',
  /** 是否使用本地 Mock 数据（true：不发真实请求，false：请求真实后端） */
  useMock: false
};
