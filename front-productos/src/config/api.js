import axios from 'axios'

export const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || ''

const baseURL = API_BASE_URL ? `${API_BASE_URL}/api` : '/api'

export const api = axios.create({ baseURL })

export const PRODUCTS_ENDPOINT = '/products'
