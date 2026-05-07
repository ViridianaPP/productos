<script setup>
import { computed, reactive, watch } from 'vue'

const UNIT_OPTIONS = ['GR', 'KG', 'ML', 'L', 'KL']

const props = defineProps({
  open: {
    type: Boolean,
    default: false,
  },
  mode: {
    type: String,
    default: 'create', // 'create' | 'edit'
  },
  initialValue: {
    type: Object,
    default: null,
  },
  saving: {
    type: Boolean,
    default: false,
  },
  fieldErrors: {
    type: Object,
    default: () => ({}),
  },
})

const emit = defineEmits(['close', 'submit'])

const title = computed(() => (props.mode === 'edit' ? 'Editar producto' : 'Crear producto'))

const form = reactive({
  name: '',
  description: '',
  content: '',
  unitOfMeasure: 'GR',
  price: '',
})

watch(
  () => [props.open, props.initialValue],
  () => {
    if (!props.open) return

    const v = props.initialValue || {}
    form.name = v.name ?? ''
    form.description = v.description ?? ''
    form.content = v.content ?? ''
    form.unitOfMeasure = v.unitOfMeasure ?? 'GR'
    form.price = v.price ?? ''
  },
  { immediate: true }
)

const namePattern = /^[\p{L}\p{M}0-9 .-]+$/u

const clientHints = computed(() => {
  const hints = {}

  const nameValue = String(form.name || '').trim()
  if (nameValue && !namePattern.test(nameValue)) {
    hints.name = 'Solo letras, acentos, números, espacios, punto y guion medio.'
  }

  const descriptionValue = String(form.description || '').trim()
  if (descriptionValue && !namePattern.test(descriptionValue)) {
    hints.description = 'Solo letras, acentos, números, espacios, punto y guion medio.'
  }

  if (String(form.content).length) {
    const contentNumber = Number(form.content)
    if (!Number.isFinite(contentNumber) || contentNumber <= 0) hints.content = 'Debe ser mayor a 0.'
  }

  if (String(form.price).length) {
    const priceNumber = Number(form.price)
    if (!Number.isFinite(priceNumber) || priceNumber <= 0) hints.price = 'Debe ser mayor a 0.'
  }

  if (form.unitOfMeasure && !UNIT_OPTIONS.includes(form.unitOfMeasure)) {
    hints.unitOfMeasure = 'Unidad inválida.'
  }

  return hints
})

const isComplete = computed(() => {
  const nameValue = String(form.name || '').trim()
  const descriptionValue = String(form.description || '').trim()
  const contentFilled = String(form.content ?? '').trim().length > 0
  const priceFilled = String(form.price ?? '').trim().length > 0
  const unitValue = String(form.unitOfMeasure || '').trim()

  return Boolean(nameValue && descriptionValue && contentFilled && priceFilled && unitValue)
})

function handleBackdropClick(e) {
  if (e.target?.dataset?.backdrop === '1') emit('close')
}

function onSubmit() {
  if (!isComplete.value) return

  const payload = {
    name: String(form.name).trim(),
    description: String(form.description).trim(),
    content: Number(form.content),
    unitOfMeasure: form.unitOfMeasure,
    price: Number(form.price),
  }

  emit('submit', payload)
}

function errorFor(field) {
  const server = props.fieldErrors?.[field]
  if (server) return String(server)

  const hint = clientHints.value?.[field]
  return hint ? String(hint) : ''
}

function hintText(field) {
  return errorFor(field) || '\u00A0'
}
</script>

<template>
  <teleport to="body">
    <div v-if="open" class="backdrop" data-backdrop="1" @click="handleBackdropClick">
      <div class="modal" role="dialog" aria-modal="true" :aria-label="title">
        <header class="modal__header">
          <h2>{{ title }}</h2>
          <button class="icon-btn" type="button" @click="$emit('close')" aria-label="Cerrar">
            <i class="pi pi-times" aria-hidden="true"></i>
          </button>
        </header>

        <form class="modal__body" @submit.prevent="onSubmit">
          <div class="grid">
            <label class="field">
              <span class="label">Nombre <span class="req">*</span></span>
              <input v-model="form.name" type="text" autocomplete="off" :disabled="saving" />
              <small class="help" :class="{ error: errorFor('name') }">{{ hintText('name') }}</small>
            </label>

            <label class="field">
              <span class="label">Descripción <span class="req">*</span></span>
              <input v-model="form.description" type="text" autocomplete="off" :disabled="saving" />
              <small class="help" :class="{ error: errorFor('description') }">{{ hintText('description') }}</small>
            </label>

            <label class="field">
              <span class="label">Contenido <span class="req">*</span></span>
              <input v-model="form.content" type="number" step="0.01" min="0" :disabled="saving" />
              <small class="help" :class="{ error: errorFor('content') }">{{ hintText('content') }}</small>
            </label>

            <label class="field">
              <span class="label">Unidad <span class="req">*</span></span>
              <select v-model="form.unitOfMeasure" :disabled="saving">
                <option v-for="u in UNIT_OPTIONS" :key="u" :value="u">{{ u }}</option>
              </select>
              <small class="help" :class="{ error: errorFor('unitOfMeasure') }">{{ hintText('unitOfMeasure') }}</small>
            </label>

            <label class="field">
              <span class="label">Precio <span class="req">*</span></span>
              <input v-model="form.price" type="number" step="0.01" min="0" :disabled="saving" />
              <small class="help" :class="{ error: errorFor('price') }">{{ hintText('price') }}</small>
            </label>
          </div>

          <footer class="modal__footer">
            <button class="btn" type="button" @click="$emit('close')" :disabled="saving">Cancelar</button>
            <button class="btn btn--primary" type="submit" :disabled="saving || !isComplete">
              {{ saving ? 'Guardando...' : 'Guardar' }}
            </button>
          </footer>
        </form>
      </div>
    </div>
  </teleport>
</template>

<style scoped>
.backdrop {
  position: fixed;
  inset: 0;
  background: rgba(0, 0, 0, 0.45);
  display: grid;
  place-items: center;
  padding: 24px;
  z-index: 50;
}

.modal {
  width: min(720px, 100%);
  border: 1px solid var(--border);
  border-radius: 14px;
  background: var(--bg);
  box-shadow: var(--shadow);
  overflow: hidden;
}

.modal__header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 16px 18px;
  border-bottom: 1px solid var(--border);
}

.modal__body {
  padding: 18px;
}

.grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 12px;
}

@media (max-width: 720px) {
  .grid {
    grid-template-columns: 1fr;
  }
}

.field {
  display: grid;
  gap: 6px;
}

.label {
  color: var(--text-h);
  font-weight: 600;
}

.req {
  color: #d00000;
}

input,
select {
  border: 1px solid var(--border);
  border-radius: 10px;
  padding: 10px 12px;
  font: inherit;
  color: var(--text-h);
  background: color-mix(in srgb, var(--bg) 95%, transparent);
}

.help {
  min-height: 16px;
  display: block;
  font-family: var(--mono);
  font-size: 12px;
  line-height: 16px;
  color: transparent;
  user-select: none;
}

.help.error {
  color: #d00000;
  user-select: text;
}

.modal__footer {
  display: flex;
  justify-content: flex-end;
  gap: 8px;
  margin-top: 14px;
}

.btn {
  border: 1px solid var(--text-h);
  background: var(--bg);
  color: var(--text-h);
  padding: 12px 18px;
  font-size: 16px;
  border-radius: 10px;
  cursor: pointer;
  min-width: 150px;
}

.btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.btn--primary {
  border-color: var(--text-h);
  background: var(--text-h);
  color: var(--bg);
}

.icon-btn {
  border: 1px solid var(--text-h);
  background: var(--bg);
  color: var(--text-h);
  width: 36px;
  height: 36px;
  border-radius: 10px;
  cursor: pointer;
  display: inline-grid;
  place-items: center;
}
</style>
