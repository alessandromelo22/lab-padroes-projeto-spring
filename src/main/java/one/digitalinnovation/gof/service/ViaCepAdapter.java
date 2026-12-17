package one.digitalinnovation.gof.service;

import one.digitalinnovation.gof.model.Endereco;
import org.springframework.stereotype.Component;

@Component
public class ViaCepAdapter implements ConsultaEndereco{


    private final ViaCepService viaCepService;

    public ViaCepAdapter(ViaCepService viaCepService) {
        this.viaCepService = viaCepService;
    }

    @Override
    public Endereco consultarEndereco(String cep) {

        return this.viaCepService.consultarCep(cep);
    }
}
