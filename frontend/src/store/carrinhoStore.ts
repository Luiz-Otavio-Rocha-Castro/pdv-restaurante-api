import { create } from 'zustand'
import { ItemPedido, Produto } from '@/types'

interface CarrinhoItem {
  produto: Produto
  quantidade: number
  valor: number
}

interface CarrinhoState {
  itens: CarrinhoItem[]
  mesaId: number | null
  adicionarItem: (produto: Produto, quantidade: number) => void
  removerItem: (produtoId: number) => void
  atualizarQuantidade: (produtoId: number, quantidade: number) => void
  setMesa: (mesaId: number | null) => void
  limpar: () => void
  calcularTotal: () => number
}

export const useCarrinhoStore = create<CarrinhoState>((set, get) => ({
  itens: [],
  mesaId: null,

  adicionarItem: (produto, quantidade) => {
    set((state) => {
      const existente = state.itens.find(i => i.produto.id === produto.id)
      if (existente) {
        return {
          itens: state.itens.map(i =>
            i.produto.id === produto.id
              ? { ...i, quantidade: i.quantidade + quantidade }
              : i
          ),
        }
      }
      return {
        itens: [...state.itens, { produto, quantidade, valor: produto.custo }],
      }
    })
  },

  removerItem: (produtoId) => {
    set((state) => ({
      itens: state.itens.filter(i => i.produto.id !== produtoId),
    }))
  },

  atualizarQuantidade: (produtoId, quantidade) => {
    if (quantidade <= 0) {
      get().removerItem(produtoId)
      return
    }
    set((state) => ({
      itens: state.itens.map(i =>
        i.produto.id === produtoId ? { ...i, quantidade } : i
      ),
    }))
  },

  setMesa: (mesaId) => set({ mesaId }),

  limpar: () => set({ itens: [], mesaId: null }),

  calcularTotal: () => {
    return get().itens.reduce((total, item) => total + item.valor * item.quantidade, 0)
  },
}))
