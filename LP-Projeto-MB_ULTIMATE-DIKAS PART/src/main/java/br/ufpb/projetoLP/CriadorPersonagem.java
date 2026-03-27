package br.ufpb.projetoLP;
import java.util.List;
public interface CriadorPersonagem {
        void validarDistribuicao() throws AtributoRepitidoException;
        default void salvarPersonagemCompleto() {
        }
        default int calcularModificador(int valor) {
            AtributosEMod calc = new AtributosEMod();
            return calc.calcularModificador(valor);
        }
        default int calcularVida(int modResistencia, int rolagemD8) {
            CalculadoraVitalidade calc = new CalculadoraVitalidade();
            return calc.calcularPVInicial(modResistencia, rolagemD8);
        }
        default int calcularPoderes(int modPresenca, int rolagemD4) {
            CalculadoraVitalidade calc = new CalculadoraVitalidade();
            return calc.calcularPoderesDiarios(modPresenca, rolagemD4);
        }
        default void rolarHabilidadesCompletas() {
        }
        default List<Integer> getAtributosRolados() {
            return new PegaLa(new Listas(), new Dado()).atributos.atributos;
        }
    }

