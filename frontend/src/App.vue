<script setup>
import { ref } from 'vue'
import GamificacaoView from './components/GamificacaoView.vue'

// Cada aba e uma tela independente; todas falam com o API Gateway (ADR-007).
const abas = [
  { id: 'gamificacao', titulo: '🎮 Gamificação', componente: GamificacaoView },
]

const abaAtiva = ref(abas[0].id)
</script>

<template>
  <main class="pagina">
    <header class="cabecalho">
      <h1>🎓 Educação Continuada Gamificada</h1>
      <p>Cursos, competências e agentes de IA para a formação de profissionais</p>
    </header>

    <nav class="abas">
      <button
        v-for="aba in abas"
        :key="aba.id"
        :class="{ ativa: aba.id === abaAtiva }"
        @click="abaAtiva = aba.id"
      >
        {{ aba.titulo }}
      </button>
    </nav>

    <template v-for="aba in abas" :key="aba.id">
      <component :is="aba.componente" v-if="aba.id === abaAtiva" />
    </template>
  </main>
</template>

<style scoped>
.pagina {
  max-width: 1100px;
  margin: 0 auto;
  padding: 1.5rem;
}

.cabecalho {
  text-align: center;
  margin-bottom: 1rem;
}

.cabecalho h1 {
  margin-bottom: 0.25rem;
}

.abas {
  display: flex;
  flex-wrap: wrap;
  gap: 0.5rem;
  justify-content: center;
  margin-bottom: 1.25rem;
}

.abas button {
  padding: 0.5rem 1rem;
  border: 1px solid #c7d2fe;
  border-radius: 999px;
  background: #fff;
  color: #3730a3;
  cursor: pointer;
}

.abas button.ativa {
  background: #4f46e5;
  border-color: #4f46e5;
  color: #fff;
}
</style>
