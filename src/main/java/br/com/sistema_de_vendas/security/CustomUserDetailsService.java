package br.com.sistema_de_vendas.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import br.com.sistema_de_vendas.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
/**
 * Classe CustomUserDetailsService do pacote br.com.sistema_de_vendas.security.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class CustomUserDetailsService implements UserDetailsService{

    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final UsuarioRepository usuarioRepository;

    @Override
    /**
     * Executa a responsabilidade de loadUserByUsername.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado com o email: " + email));
    }



}

