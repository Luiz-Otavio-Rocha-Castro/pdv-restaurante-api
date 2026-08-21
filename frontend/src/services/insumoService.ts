import { Insumo } from '@/types'
import { mockInsumos } from '@/mocks/data'

const delay = (ms: number = 300) => new Promise(resolve => setTimeout(resolve, ms))

let insumos = [...mockInsumos]

export async function listarInsumos(): Promise<Insumo[]> {
  await delay()
  return [...insumos]
}

export async function buscarInsumoPorId(id: number): Promise<Insumo> {
  await delay()
  const insumo = insumos.find(i => i.id === id)
  if (!insumo) throw new Error('Insumo não encontrado')
  return { ...insumo }
}

export async function criarInsumo(insumo: Omit<Insumo, 'id'>): Promise<Insumo> {
  await delay()
  const novo = { ...insumo, id: Math.max(...insumos.map(i => i.id)) + 1 }
  insumos.push(novo)
  return { ...novo }
}

export async function atualizarInsumo(id: number, dados: Partial<Insumo>): Promise<Insumo> {
  await delay()
  const index = insumos.findIndex(i => i.id === id)
  if (index === -1) throw new Error('Insumo não encontrado')
  insumos[index] = { ...insumos[index], ...dados }
  return { ...insumos[index] }
}

export async function excluirInsumo(id: number): Promise<void> {
  await delay()
  insumos = insumos.filter(i => i.id !== id)
}
