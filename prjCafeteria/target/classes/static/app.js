const URL_CLIENTES = "http://localhost:8080/clientes";
const URL_PEDIDOS = "http://localhost:8080/pedidos";

function nextStep(step) {
    document.querySelectorAll('.step').forEach(s => s.classList.remove('active'));
    document.getElementById(`step${step}`).classList.add('active');
    document.getElementById('ind1').classList.toggle('active-line', step === 1);
    document.getElementById('ind2').classList.toggle('active-line', step === 2);
}

document.getElementById('multiStepForm').addEventListener('submit', async function(e) {
    e.preventDefault();

    const dadosCliente = {
        nome: document.getElementById('nomeCliente').value,
        email: document.getElementById('emailCliente').value
    };

    try {
        const resCli = await fetch(URL_CLIENTES, {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify(dadosCliente)
        });
        const cliSalvo = await resCli.json();

        alert(`✨ Cadastro realizado!\nSeu ID de Cliente é: ${cliSalvo.idCliente}`);

        const dadosPedido = {
            descricao: document.getElementById('descricao').value,
            valorTotal: parseFloat(document.getElementById('valorTotal').value),
            dataPedido: document.getElementById('dataPedido').value,
            cliente: { idCliente: cliSalvo.idCliente }
        };

        const resPed = await fetch(URL_PEDIDOS, {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify(dadosPedido)
        });

        if (resPed.ok) {
            alert("✅ Pedido vinculado com sucesso!");
            document.getElementById('multiStepForm').reset();
            nextStep(1);
        }
    } catch (err) {
        alert("Erro na comunicação com o servidor.");
    }
});

function buscarPedido() {
    const id = document.getElementById('idBusca').value;
    const corpo = document.getElementById('corpoBusca');
    const tabela = document.getElementById('tabelaResultado');

    if(!id) return alert("Digite um ID para buscar.");

    fetch(`${URL_PEDIDOS}/${id}`)
        .then(res => {
            if (!res.ok) throw new Error();
            return res.json();
        })
        .then(p => {
            tabela.style.display = 'table';
            corpo.innerHTML = `
                <tr>
                    <td>${p.descricao}</td>
                    <td>R$ ${p.valorTotal.toFixed(2)}</td>
                    <td>${p.cliente ? p.cliente.nome : 'N/A'}</td>
                    <td><strong>${p.cliente ? p.cliente.idCliente : 'N/A'}</strong></td>
                    <td>
                        <button class="btn-del" onclick="deletarPedido(${id})">🗑️ Excluir</button>
                    </td>
                </tr>
            `;
        })
        .catch(() => {
            alert("Pedido não encontrado!");
            tabela.style.display = 'none';
        });
}

// NOVA FUNÇÃO: Deletar pedido pelo ID
async function deletarPedido(id) {
    if (!confirm(`Deseja realmente excluir o pedido #${id}?`)) return;

    try {
        const res = await fetch(`${URL_PEDIDOS}/${id}`, {
            method: 'DELETE'
        });

        if (res.ok) {
            alert("✅ Pedido removido com sucesso!");
            // Esconde a tabela e limpa a busca
            document.getElementById('tabelaResultado').style.display = 'none';
            document.getElementById('idBusca').value = '';
        } else {
            alert("❌ Erro ao excluir o pedido.");
        }
    } catch (err) {
        alert("Erro ao conectar com o servidor.");
    }
}