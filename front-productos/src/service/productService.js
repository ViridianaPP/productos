import { api, PRODUCTS_ENDPOINT } from '../config/api'

function buildApiError(source) {
  const body = source?.response?.data ?? source
  const message = body?.message || source?.message || 'Ocurrió un error.'

  const fieldErrors = {}
  const data = body?.data
  if (data && typeof data === 'object' && !Array.isArray(data)) {
    for (const [key, value] of Object.entries(data)) {
      if (Array.isArray(value)) fieldErrors[key] = value.filter(Boolean).join('\n')
      else if (value != null) fieldErrors[key] = String(value)
    }
  }

  const err = new Error(message)
  err.api = { message, fieldErrors }
  return err
}

export async function listProducts() {
  try {
    const { data: body } = await api.get(PRODUCTS_ENDPOINT)
    if (body?.success === false) throw buildApiError(body)
    return {
      message: body?.message,
      status: body?.status,
      data: Array.isArray(body?.data) ? body.data : [],
    }
  } catch (e) {
    throw buildApiError(e)
  }
}

export async function getProductById(id) {
  if (!Number.isFinite(id) || id <= 0) {
    const err = new Error('El id debe ser mayor a 0')
    err.api = { message: err.message, fieldErrors: {} }
    throw err
  }

  try {
    const { data: body } = await api.get(`${PRODUCTS_ENDPOINT}/${id}`)
    if (body?.success === false) throw buildApiError(body)
    return {
      message: body?.message,
      status: body?.status,
      data: body?.data,
    }
  } catch (e) {
    throw buildApiError(e)
  }
}

export async function createProduct(payload) {
  try {
    const { data: body } = await api.post(PRODUCTS_ENDPOINT, payload)
    if (body?.success === false) throw buildApiError(body)
    return {
      message: body?.message,
      status: body?.status,
      data: body?.data,
    }
  } catch (e) {
    throw buildApiError(e)
  }
}

export async function updateProduct(id, payload) {
  if (!Number.isFinite(id) || id <= 0) {
    const err = new Error('El id debe ser mayor a 0')
    err.api = { message: err.message, fieldErrors: {} }
    throw err
  }

  try {
    const { data: body } = await api.put(`${PRODUCTS_ENDPOINT}/${id}`, payload)
    if (body?.success === false) throw buildApiError(body)
    return {
      message: body?.message,
      status: body?.status,
      data: body?.data,
    }
  } catch (e) {
    throw buildApiError(e)
  }
}

export async function deleteProduct(id) {
  if (!Number.isFinite(id) || id <= 0) {
    const err = new Error('El id debe ser mayor a 0')
    err.api = { message: err.message, fieldErrors: {} }
    throw err
  }

  try {
    const { data: body } = await api.delete(`${PRODUCTS_ENDPOINT}/${id}`)
    if (body?.success === false) throw buildApiError(body)
    return {
      message: body?.message,
      status: body?.status,
      data: body?.data,
    }
  } catch (e) {
    throw buildApiError(e)
  }
}
