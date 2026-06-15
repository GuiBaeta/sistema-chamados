package com.codificar.chamados.config;

import com.codificar.chamados.enums.Prioridade;
import com.codificar.chamados.enums.Status;
import com.codificar.chamados.model.Chamado;
import com.codificar.chamados.model.Responsavel;
import com.codificar.chamados.repository.ChamadoRepository;
import com.codificar.chamados.repository.ResponsavelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final ResponsavelRepository responsavelRepository;
    private final ChamadoRepository chamadoRepository;

    @Override
    public void run(String... args) {
        // Responsáveis
        Responsavel ana = responsavelRepository.save(new Responsavel("Ana Costa", "ana.costa@empresa.com", "TI"));
        Responsavel bruno = responsavelRepository.save(new Responsavel("Bruno Souza", "bruno.souza@empresa.com", "TI"));
        Responsavel carla = responsavelRepository.save(new Responsavel("Carla Menezes", "carla.menezes@empresa.com", "Infraestrutura"));
        Responsavel diego = responsavelRepository.save(new Responsavel("Diego Lima", "diego.lima@empresa.com", "Suporte"));

        // Chamados de exemplo
        criarChamado("Computador travando ao abrir o sistema", "O computador da recepção trava toda vez que o sistema de gestão é aberto. Já reiniciei várias vezes mas o problema persiste.", Prioridade.ALTA, Status.ABERTO, ana, "Maria Silva");
        criarChamado("Impressora sem papel", "A impressora do 3º andar está sem papel e não consigo localizar o estoque.", Prioridade.BAIXA, Status.RESOLVIDO, bruno, "João Pereira");
        criarChamado("Cadeira com defeito", "A cadeira do meu posto está com o encosto quebrado. Preciso de substituição.", Prioridade.MEDIA, Status.EM_ANDAMENTO, carla, "Patricia Rocha");
        criarChamado("Acesso ao sistema bloqueado", "Minha senha do sistema de RH expirou e não consigo mais acessar.", Prioridade.ALTA, Status.ABERTO, diego, "Roberto Alves");
        criarChamado("Atualização de software", "Solicito a atualização do pacote Office para a versão mais recente.", Prioridade.BAIXA, Status.FECHADO, ana, "Fernanda Castro");
        criarChamado("Internet lenta no setor financeiro", "A conexão de internet no setor financeiro está muito lenta desde ontem à tarde, impactando o trabalho de toda a equipe.", Prioridade.ALTA, Status.EM_ANDAMENTO, bruno, "Carlos Mendes");
    }

    private void criarChamado(String titulo, String descricao, Prioridade prioridade, Status status,
                               Responsavel responsavel, String solicitante) {
        Chamado c = new Chamado();
        c.setTitulo(titulo);
        c.setDescricao(descricao);
        c.setPrioridade(prioridade);
        c.setStatus(status);
        c.setResponsavel(responsavel);
        c.setSolicitante(solicitante);
        chamadoRepository.save(c);
    }
}