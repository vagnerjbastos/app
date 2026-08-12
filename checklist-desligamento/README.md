# Checklist Desligamento - Guia de Desligamento para Pequenas Empresas

## 📱 Visão Geral do App

Aplicativo Android que fornece um **guia passo a passo** para o processo correto de desligamento de funcionários, focado em pequenas empresas sem departamento de RH dedicado.

### Problema que Resolve
- Pequenas empresas e escritórios de contabilidade erram a sequência de eventos no eSocial (S-2299/S-2500)
- Multas trabalhistas por fazer os passos na ordem errada
- Falta de conhecimento sobre a sequência correta: **eSocial → FGTS Digital → Empregador Web**

## 🎯 Público-Alvo
- Donos de pequenas empresas sem musculatura de RH
- Escritórios de contabilidade pequenos
- Profissionais autônomos que contratam funcionários

## ✨ Funcionalidades Principais

### 1. Checklist Interativo
- 12 passos essenciais do processo de desligamento
- Ordem correta pré-definida para evitar erros
- Validação de sequência (alerta se tentar pular passos)

### 2. Sistemas Envolvidos (com badges coloridos)
- 🔵 **eSocial** (Azul) - Eventos S-2299 e S-2500
- 🟠 **FGTS Digital** (Laranja) - Declaração e pagamento do FGTS
- 🟢 **Empregador Web** (Verde) - Seguro-desemprego e documentação

### 3. Persistência de Dados
- Salva progresso automaticamente
- Retoma de onde parou
- Botões para "Novo Processo" e "Reiniciar Checklist"

### 4. Monitoramento de Progresso
- Contador de passos completados
- Porcentagem de conclusão
- Mensagem de parabéns ao finalizar

## 📋 Passos do Checklist

### Fase 1: Preparação
1. Verificar data do desligamento
2. Calcular verbas rescisórias

### Fase 2: eSocial (PRIMEIRO)
3. Evento S-2299 - Desligamento ⚠️ CRÍTICO
4. Evento S-2500 - Verbas Rescisórias ⚠️ NUNCA FAZER ANTES DO S-2299
5. Gerar DAE no eSocial

### Fase 3: FGTS Digital (DEPOIS do eSocial)
6. Acessar FGTS Digital ⚠️ SÓ DEPOIS DO eSocial PROCESSADO
7. Declarar informações do FGTS
8. Gerar GRFC (Guia do FGTS)
9. Confirmar pagamento do FGTS

### Fase 4: Empregador Web (POR ÚLTIMO)
10. Acessar Empregador Web ⚠️ SÓ DEPOIS DE eSocial E FGTS CONCLUÍDOS
11. Solicitar Seguro-Desemprego
12. Entregar documentação ao funcionário

## 🏗️ Estrutura do Projeto

```
checklist-desligamento/
├── app/
│   ├── src/main/
│   │   ├── java/com/checklist/desligamento/
│   │   │   ├── MainActivity.java          # Tela principal com lógica do checklist
│   │   │   ├── ChecklistItem.java         # Modelo de dados
│   │   │   └── ChecklistAdapter.java      # Adapter do RecyclerView
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   │   ├── activity_main.xml      # Layout da tela principal
│   │   │   │   └── item_checklist.xml     # Layout de cada item da lista
│   │   │   ├── values/
│   │   │   │   ├── strings.xml
│   │   │   │   ├── colors.xml
│   │   │   │   └── styles.xml
│   │   │   ├── drawable/
│   │   │   │   └── ic_launcher_foreground.xml
│   │   │   └── mipmap-*/
│   │   └── AndroidManifest.xml
│   └── build.gradle
├── build.gradle
├── settings.gradle
└── gradle.properties
```

## 🛠️ Tecnologias Utilizadas

- **Linguagem**: Java
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)
- **Bibliotecas**:
  - AndroidX RecyclerView
  - AndroidX CardView
  - Gson (persistência JSON)
  - Material Design

## 🚀 Como Buildar

1. Abra o projeto no Android Studio
2. Aguarde o Gradle sync
3. Execute em um emulador ou dispositivo físico

## 💰 Modelo de Negócio Sugerido

Este app resolve uma dor real e cara (multas trabalhistas). Sugestões:

- **Versão Gratuita**: Checklist básico com anúncios
- **Versão Premium (R$ 29,90/mês)**: 
  - Sem anúncios
  - Múltiplos processos simultâneos
  - Lembretes de prazos
  - Exportação de relatório em PDF
  - Links diretos para os sistemas governamentais

## 📈 Próximos Passos Sugeridos

1. Adicionar autenticação para sincronização em nuvem
2. Implementar notificações de prazos
3. Adicionar calculadora de verbas rescisórias
4. Criar versão web para escritórios de contabilidade
5. Integração com APIs do eSocial (quando disponível)

## ⚠️ Aviso Legal

Este app é um guia informativo. Sempre consulte um contador ou advogado trabalhista para casos específicos.

---

**Autor**: Desenvolvido para atender pequenas empresas brasileiras
**Licença**: Uso comercial permitido
