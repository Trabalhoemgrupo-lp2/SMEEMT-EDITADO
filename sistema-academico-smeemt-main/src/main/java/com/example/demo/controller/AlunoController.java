package com.example.demo.controller;

import com.example.demo.model.Aluno;
import com.example.demo.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AlunoController {

    @Autowired
    private AlunoRepository alunoRepository;

    // ✅ Lista todos os alunos
    @GetMapping("/alunos")
    public String listarAlunos(Model model) {
        model.addAttribute("alunos", alunoRepository.findAll());
        return "alunos"; // alunos.html
    }

    // ✅ Abre o formulário de novo aluno
    @GetMapping("/cadastro-aluno")
    public String formAluno(Model model) {
        model.addAttribute("aluno", new Aluno());
        return "cadastro-aluno";
    }

    // ✅ Salva (cria ou atualiza) o aluno
    @PostMapping("/salvar-aluno")
    public String salvarAluno(Aluno aluno) {
        alunoRepository.save(aluno);
        return "redirect:/alunos";
    }

    // ✅ Abre o formulário de edição com os dados preenchidos
    @GetMapping("/editar-aluno/{id}")
    public String editarAluno(@PathVariable("id") Long id, Model model) {
        Aluno aluno = alunoRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Aluno não encontrado: " + id));
        model.addAttribute("aluno", aluno);
        return "cadastro-aluno"; // volta pro mesmo form, mas com dados preenchidos
    }

    // ✅ Exclui o aluno
    @GetMapping("/excluir-aluno/{id}")
    public String excluirAluno(@PathVariable("id") Long id) {
        alunoRepository.deleteById(id);
        return "redirect:/alunos";
    }
}
