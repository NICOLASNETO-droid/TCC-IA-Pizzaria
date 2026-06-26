import api from "./api";

export async function listarProdutos() {
  const { data } = await api.get("/produtos");
  return data;
}

export async function criarPedido(payload) {
  const { data } = await api.post("/pedidos", payload);
  return data;
}

export async function listarPedidos() {
  const usuario = JSON.parse(localStorage.getItem("usuario") || "null");
  if (!usuario?.id) {
    return [];
  }
  const { data } = await api.get("/pedidos", { params: { usuarioId: usuario?.id } });
  return data;
}

export async function confirmarPedido(payload) {
  const { data } = await api.post("/pedidos", payload);
  return data;
}
