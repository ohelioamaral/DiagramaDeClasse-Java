import model.*;
import java.util.Date;

public class App {
    public static void main(String[] args) throws Exception {
        // Testando a classe Usuario
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNomeCompleto("Joao Silva");
        usuario.setNomeUsuario("joao.silva");
        usuario.setSenha("123456");
        usuario.setAtivo(true);
        usuario.setPapel("ADMIN");

        System.out.println("=== Teste da classe Usuario ===");
        System.out.println("ID: " + usuario.getId());
        System.out.println("Nome Completo: " + usuario.getNomeCompleto());
        System.out.println("Nome de Usuario: " + usuario.getNomeUsuario());
        System.out.println("Senha: " + usuario.getSenha());
        System.out.println("Ativo: " + usuario.getAtivo());
        System.out.println("Papel: " + usuario.getPapel());
        
        // Testando a classe Paciente
        Paciente paciente = new Paciente();
        paciente.setId(1L);
        paciente.setNome("Maria Santos");
        paciente.setEmail("maria@email.com");
        paciente.setTelefone("(11) 99999-9999");
        paciente.setDataNascimento(new Date());
        paciente.setGrupoSanguineo("A+");
        paciente.setSexo("F");
        paciente.setCep("01234-567");
        paciente.setEndereco("Av. Brasil, 123");
        paciente.setCidade("Sao Paulo");
        paciente.setEstado("SP");
        
        System.out.println("\n=== Teste da classe Paciente ===");
        System.out.println("ID: " + paciente.getId());
        System.out.println("Nome: " + paciente.getNome());
        System.out.println("Email: " + paciente.getEmail());
        System.out.println("Telefone: " + paciente.getTelefone());
        System.out.println("Data de Nascimento: " + paciente.getDataNascimento());
        System.out.println("Grupo Sanguineo: " + paciente.getGrupoSanguineo());
        System.out.println("Sexo: " + paciente.getSexo());
        System.out.println("CEP: " + paciente.getCep());
        System.out.println("Endereco: " + paciente.getEndereco());
        System.out.println("Cidade: " + paciente.getCidade());
        System.out.println("Estado: " + paciente.getEstado());

        // Testando a classe Atendimento
        Atendimento atendimento = new Atendimento();
        atendimento.setId(1L);
        atendimento.setData(new Date());
        atendimento.setHora(new Date());
        atendimento.setValor(150.00);
        atendimento.setStatus("AGENDADO");
        atendimento.setObservacoes("Primeira consulta do paciente");

        System.out.println("\n=== Teste da classe Atendimento ===");
        System.out.println("ID: " + atendimento.getId());
        System.out.println("Data: " + atendimento.getData());
        System.out.println("Hora: " + atendimento.getHora());
        System.out.println("Valor: " + atendimento.getValor());
        System.out.println("Status: " + atendimento.getStatus());
        System.out.println("Observacoes: " + atendimento.getObservacoes());

        // Testando a classe Convenio
        Convenio convenio = new Convenio();
        convenio.setId(1L);
        convenio.setNome("Plano Saude Plus");
        convenio.setRazaoSocial("Plano Saude Plus LTDA");
        convenio.setCnpj("12.345.678/0001-90");
        convenio.setRepresentante("Carlos Representante");
        convenio.setEmail("contato@planosaude.com");
        convenio.setTelefone("(11) 3333-3333");
        convenio.setAtivo(true);

        System.out.println("\n=== Teste da classe Convenio ===");
        System.out.println("ID: " + convenio.getId());
        System.out.println("Nome: " + convenio.getNome());
        System.out.println("Razao Social: " + convenio.getRazaoSocial());
        System.out.println("CNPJ: " + convenio.getCnpj());
        System.out.println("Representante: " + convenio.getRepresentante());
        System.out.println("Email: " + convenio.getEmail());
        System.out.println("Telefone: " + convenio.getTelefone());
        System.out.println("Ativo: " + convenio.getAtivo());

        // Testando a classe Especialidade
        Especialidade especialidade = new Especialidade();
        especialidade.setId(1L);
        especialidade.setNome("Cardiologia");

        System.out.println("\n=== Teste da classe Especialidade ===");
        System.out.println("ID: " + especialidade.getId());
        System.out.println("Nome: " + especialidade.getNome());

        // Testando a classe Profissional
        Profissional profissional = new Profissional();
        profissional.setId(1L);
        profissional.setNome("Dr. Roberto Medico");
        profissional.setRegistroConselho("CRM 12345");
        profissional.setTelefone("(11) 98765-4321");
        profissional.setEmail("dr.roberto@clinica.com");

        System.out.println("\n=== Teste da classe Profissional ===");
        System.out.println("ID: " + profissional.getId());
        System.out.println("Nome: " + profissional.getNome());
        System.out.println("Registro Conselho: " + profissional.getRegistroConselho());
        System.out.println("Telefone: " + profissional.getTelefone());
        System.out.println("Email: " + profissional.getEmail());

        // Testando a classe Unidade
        Unidade unidade = new Unidade();
        unidade.setId(1L);
        unidade.setNome("Clinica Central");
        unidade.setEndereco("Rua Principal, 123 - Centro");

        System.out.println("\n=== Teste da classe Unidade ===");
        System.out.println("ID: " + unidade.getId());
        System.out.println("Nome: " + unidade.getNome());
        System.out.println("Endereco: " + unidade.getEndereco());
    }
}
