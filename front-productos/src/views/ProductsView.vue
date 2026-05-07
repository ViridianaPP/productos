<script setup>
import { computed, onMounted, ref } from 'vue'
import Swal from 'sweetalert2'

import { API_BASE_URL } from '../config/api'
import {
  createProduct,
  deleteProduct,
  listProducts,
  updateProduct,
} from '../service/productService'

import ProductTable from '../components/products/ProductTable.vue'
import ProductFormModal from '../components/products/ProductFormModal.vue'

const loading = ref(false)
const saving = ref(false)
const items = ref([])

const modalOpen = ref(false)
const modalMode = ref('create')
const editingItem = ref(null)
const fieldErrors = ref({})

const apiWarning = computed(() => {
  if (API_BASE_URL) return ''
  return 'No está configurado VITE_API_BASE_URL (se usará la misma URL del front).'
})

async function fetchProducts() {
  loading.value = true
  try {
    const res = await listProducts()
    items.value = res.data
  } catch (e) {
    await Swal.fire({
      icon: 'error',
      title: 'Error',
      text: e?.api?.message || e?.message || 'No se pudo listar productos.',
    })
  } finally {
    loading.value = false
  }
}

function openCreate() {
  modalMode.value = 'create'
  editingItem.value = null
  fieldErrors.value = {}
  modalOpen.value = true
}

function openEdit(product) {
  modalMode.value = 'edit'
  editingItem.value = product
  fieldErrors.value = {}
  modalOpen.value = true
}

function closeModal() {
  modalOpen.value = false
  fieldErrors.value = {}
}

async function handleSubmit(payload) {
  saving.value = true
  fieldErrors.value = {}

  try {
    if (modalMode.value === 'edit') {
      const id = Number(editingItem.value?.id)
      const res = await updateProduct(id, payload)
      await Swal.fire({
        icon: 'success',
        title: 'Listo',
        text: res.message || 'Producto actualizado.',
        timer: 1400,
        showConfirmButton: false,
      })
    } else {
      const res = await createProduct(payload)
      await Swal.fire({
        icon: 'success',
        title: 'Listo',
        text: res.message || 'Producto creado.',
        timer: 1400,
        showConfirmButton: false,
      })
    }

    closeModal()
    await fetchProducts()
  } catch (e) {
    fieldErrors.value = e?.api?.fieldErrors || {}

    await Swal.fire({
      icon: 'error',
      title: 'No se pudo guardar',
      text: e?.api?.message || e?.message || 'Revisa los datos.',
    })
  } finally {
    saving.value = false
  }
}

async function confirmRemove(product) {
  const id = Number(product?.id)
  const name = product?.name || `#${id}`

  const result = await Swal.fire({
    icon: 'warning',
    title: 'Confirmar eliminación',
    text: `¿Eliminar el producto ${name}?`,
    showCancelButton: true,
    confirmButtonText: 'Sí, eliminar',
    cancelButtonText: 'Cancelar',
  })

  if (!result.isConfirmed) return

  try {
    const res = await deleteProduct(id)
    await Swal.fire({
      icon: 'success',
      title: 'Eliminado',
      text: res.message || 'Producto eliminado.',
      timer: 1200,
      showConfirmButton: false,
    })
    await fetchProducts()
  } catch (e) {
    await Swal.fire({
      icon: 'error',
      title: 'No se pudo eliminar',
      text: e?.api?.message || e?.message || 'Intenta nuevamente.',
    })
  }
}

onMounted(fetchProducts)
</script>

<template>
  <main class="page">
    <div v-if="apiWarning" class="banner">
      <strong>Atención:</strong> {{ apiWarning }}
    </div>

    <ProductTable
      :items="items"
      :loading="loading"
      @create="openCreate"
      @edit="openEdit"
      @remove="confirmRemove"
    />

    <ProductFormModal
      :open="modalOpen"
      :mode="modalMode"
      :initial-value="editingItem"
      :saving="saving"
      :field-errors="fieldErrors"
      @close="closeModal"
      @submit="handleSubmit"
    />
  </main>
</template>

<style scoped>
.page {
  width: 100%;
  margin: 0;
  padding: 20px;
  box-sizing: border-box;
}

.banner {
  border: 1px solid var(--border);
  background: var(--code-bg);
  color: var(--text-h);
  padding: 12px 14px;
  border-radius: 12px;
  margin-bottom: 16px;
}
</style>
