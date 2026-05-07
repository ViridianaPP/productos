<script setup>
defineProps({
  items: {
    type: Array,
    default: () => [],
  },
  loading: {
    type: Boolean,
    default: false,
  },
})

defineEmits(['create', 'edit', 'remove'])
</script>

<template>
  <section class="wrap">
    <header class="header">
      <div>
        <h1 class="title">Productos</h1>
      </div>

      <div class="actions">
        <button class="btn btn--primary" type="button" @click="$emit('create')">
          <i class="pi pi-plus" aria-hidden="true"></i>
          Nuevo
        </button>
      </div>
    </header>

    <table class="table" aria-label="Tabla de productos">
      <thead>
        <tr>
          <th style="width: 72px">ID</th>
          <th>Nombre</th>
          <th>Descripción</th>
          <th style="width: 160px">Contenido</th>
          <th style="width: 140px">Precio</th>
          <th style="width: 120px">Acciones</th>
        </tr>
      </thead>
      <tbody>
        <tr v-if="loading">
          <td colspan="6" class="center muted">Cargando...</td>
        </tr>
        <tr v-else-if="!items.length">
          <td colspan="6" class="center muted">Sin productos</td>
        </tr>
        <tr v-else v-for="p in items" :key="p.id">
          <td class="mono">{{ p.id }}</td>
          <td>{{ p.name }}</td>
          <td class="truncate" :title="p.description">{{ p.description }}</td>
          <td class="mono">{{ p.content }} {{ p.unitOfMeasure }}</td>
          <td class="mono">{{ p.price }}</td>
          <td>
            <div class="row-actions">
              <button
                class="action-icon"
                type="button"
                title="Editar"
                aria-label="Editar"
                @click="$emit('edit', p)"
              >
                <i class="pi pi-pencil" aria-hidden="true"></i>
              </button>
              <button
                class="action-icon"
                type="button"
                title="Eliminar"
                aria-label="Eliminar"
                @click="$emit('remove', p)"
              >
                <i class="pi pi-trash" aria-hidden="true"></i>
              </button>
            </div>
          </td>
        </tr>
      </tbody>
    </table>
  </section>
</template>

<style scoped>
.wrap {
  width: 100%;
  overflow-x: auto;
}

.header {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  gap: 12px;
  padding: 10px 0 14px;
}

.title {
  margin: 0;
  font-size: 32px;
  font-weight: 900;
  color: var(--text-h);
  letter-spacing: -0.4px;
}

.actions {
  display: flex;
  gap: 8px;
  align-items: center;
}

.table {
  width: 100%;
  border-collapse: collapse;
  min-width: 760px;
}

.table th,
.table td {
  text-align: left;
  padding: 8px 12px;
  border-bottom: 1px solid var(--border);
  vertical-align: middle;
}

.table thead th {
  color: var(--text-h);
  font-weight: 700;
}

.center {
  text-align: center;
}

.mono {
  font-family: var(--mono);
}

.truncate {
  max-width: 440px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.row-actions {
  display: flex;
  gap: 6px;
}

.btn {
  border: 1px solid var(--text-h);
  background: var(--bg);
  color: var(--text-h);
  padding: 12px 18px;
  font-size: 16px;
  border-radius: 10px;
  cursor: pointer;
  transition: background 0.15s ease;
  display: inline-flex;
  align-items: center;
  gap: 8px;
  min-width: 160px;
  justify-content: center;
}

.btn--primary:hover {
  background: #1b1b1b;
}

.btn--primary:active {
  background: #222;
}


.btn:not(.btn--primary):hover {
  background: var(--code-bg);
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

.action-icon {
  width: 34px;
  height: 34px;
  border-radius: 10px;
  border: 0;
  background: transparent;
  color: var(--text-h);
  display: inline-grid;
  place-items: center;
  cursor: pointer;
}

.action-icon:hover {
  background: var(--code-bg);
}
</style>
