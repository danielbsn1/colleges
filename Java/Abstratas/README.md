# Classes Abstratas

## O que é?

Uma **classe abstrata** é uma classe que não pode ser instanciada diretamente — ela serve como modelo para outras classes. Ela pode ter métodos concretos (com implementação) e métodos abstratos (sem implementação), que obrigam as subclasses a fornecer o comportamento.

Em Java, usa-se `abstract` na declaração da classe e do método.

## Como funciona?

```
Paciente (classe abstrata)
├── PacienteInternado   → implementa realizarExame()
├── PacienteEmergencia  → implementa realizarExame()
└── PacienteConsulta    → implementa realizarExame()
```

Nenhuma classe pode fazer `new Paciente()` diretamente. É obrigatório usar uma das subclasses concretas.

## Arquivos

| Arquivo | Descrição |
|---------|-----------|
| `Paciente.java` | Classe abstrata com atributos comuns e o método abstrato `realizarExame()` |
| `PacienteInternado.java` | Implementa `realizarExame()` para pacientes internados em quarto |
| `PacienteEmergencia.java` | Implementa `realizarExame()` para pacientes em emergência |
| `PacienteConsulta.java` | Implementa `realizarExame()` para pacientes em consulta |
| `SistemaHospital.java` | Classe principal que cria os pacientes e chama `realizarExame()` |
| `Veiculo.java` | Exemplo adicional de classe com métodos concretos herdáveis |
| `Onibus.java` | Subclasse de Veiculo |

## Exemplo

```java
public abstract class Paciente {
    public abstract void realizarExame(); // obriga as subclasses a implementar
}

public class PacienteInternado extends Paciente {
    @Override
    public void realizarExame() {
        System.out.println("Paciente sendo monitorado no quarto.");
    }
}
```

## Conceitos relacionados

- `abstract class` — classe que não pode ser instanciada diretamente
- `abstract void metodo()` — método sem corpo que deve ser implementado pela subclasse
- `@Override` — indica que o método está sobrescrevendo o da superclasse
- Diferença para interface: classe abstrata pode ter atributos e métodos concretos
