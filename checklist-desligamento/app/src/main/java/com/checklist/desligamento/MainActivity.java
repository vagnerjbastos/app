package com.checklist.desligamento;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainActivity extends AppCompatActivity implements ChecklistAdapter.OnItemCheckedChangeListener {
    
    private RecyclerView recyclerView;
    private ChecklistAdapter adapter;
    private List<ChecklistItem> checklistItems;
    private TextView progressText;
    private Button resetButton;
    private Button newProcessButton;
    
    private static final String PREFS_NAME = "ChecklistPrefs";
    private static final String KEY_CHECKLIST = "checklist_data";
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        recyclerView = findViewById(R.id.recyclerView);
        progressText = findViewById(R.id.progressText);
        resetButton = findViewById(R.id.resetButton);
        newProcessButton = findViewById(R.id.newProcessButton);
        
        // Inicializa lista com itens do checklist de desligamento
        initializeChecklist();
        
        // Configura RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ChecklistAdapter(checklistItems, this);
        recyclerView.setAdapter(adapter);
        
        // Carrega dados salvos
        loadSavedData();
        
        // Atualiza progresso
        updateProgress();
        
        // Botão de reset
        resetButton.setOnClickListener(v -> {
            for (ChecklistItem item : checklistItems) {
                item.setCompleted(false);
            }
            saveData();
            adapter.notifyDataSetChanged();
            updateProgress();
            Toast.makeText(this, "Checklist reiniciado", Toast.LENGTH_SHORT).show();
        });
        
        // Botão de novo processo
        newProcessButton.setOnClickListener(v -> {
            for (ChecklistItem item : checklistItems) {
                item.setCompleted(false);
            }
            saveData();
            adapter.notifyDataSetChanged();
            updateProgress();
            Toast.makeText(this, "Novo processo de desligamento iniciado", Toast.LENGTH_SHORT).show();
        });
    }
    
    private void initializeChecklist() {
        checklistItems = new ArrayList<>();
        
        // ORDEM CORRETA: eSocial primeiro, depois FGTS Digital, depois Empregador Web
        // Esta sequência evita multas trabalhistas
        
        // FASE 1: Preparação (antes do desligamento)
        checklistItems.add(new ChecklistItem(1, 
            "Verificar data do desligamento", 
            "Confirme a data correta do último dia trabalhado. Isso afeta todos os prazos.", 
            "Preparação", 1));
            
        checklistItems.add(new ChecklistItem(2, 
            "Calcular verbas rescisórias", 
            "Saldo de salário, férias proporcionais, 13º proporcional, multa FGTS (se aplicável)", 
            "Preparação", 2));
        
        // FASE 2: eSocial (PRIMEIRO - Obrigatório antes de tudo)
        checklistItems.add(new ChecklistItem(3, 
            "Evento S-2299 - Desligamento", 
            "⚠️ PRIMEIRO PASSO CRÍTICO: Registrar o desligamento no eSocial dentro do prazo (até o dia seguinte ao desligamento). Este evento gera a base para todo o resto.", 
            "eSocial", 3));
            
        checklistItems.add(new ChecklistItem(4, 
            "Evento S-2500 - Verbas Rescisórias", 
            "⚠️ SEGUNDO PASSO: Informar as verbas rescisórias APÓS o S-2299. Nunca faça antes! A ordem errada aqui causa multa.", 
            "eSocial", 4));
            
        checklistItems.add(new ChecklistItem(5, 
            "Gerar DAE no eSocial", 
            "Após enviar S-2299 e S-2500, gere a Guia DAE unificada (INSS + IRRF + outras retenções)", 
            "eSocial", 5));
        
        // FASE 3: FGTS Digital (DEPOIS do eSocial)
        checklistItems.add(new ChecklistItem(6, 
            "Acessar FGTS Digital", 
            "⚠️ SÓ ACESSE DEPOIS DO eSocial ESTAR PROCESSADO. Login com gov.br no site da Caixa.", 
            "FGTS Digital", 6));
            
        checklistItems.add(new ChecklistItem(7, 
            "Declarar informações do FGTS", 
            "Informar valores depositáveis (8% ou 2% + 40% de multa se demissão sem justa causa)", 
            "FGTS Digital", 7));
            
        checklistItems.add(new ChecklistItem(8, 
            "Gerar GRFC (Guia do FGTS)", 
            "Gerar guia para pagamento do FGTS. Prazo: até o dia 7 do mês seguinte ao desligamento.", 
            "FGTS Digital", 8));
            
        checklistItems.add(new ChecklistItem(9, 
            "Confirmar pagamento do FGTS", 
            "Efetuar pagamento da GRFC e guardar comprovante. Obrigatório para entrega da CTPS.", 
            "FGTS Digital", 9));
        
        // FASE 4: Empregador Web (POR ÚLTIMO)
        checklistItems.add(new ChecklistItem(10, 
            "Acessar Empregador Web", 
            "⚠️ SÓ ACESSE DEPOIS QUE eSocial E FGTS Digital ESTIVEREM CONCLUÍDOS. Site da Caixa.", 
            "Empregador Web", 10));
            
        checklistItems.add(new ChecklistItem(11, 
            "Solicitar Seguro-Desemprego", 
            "Se o funcionário tiver direito, solicitar o Seguro-Desemprego pelo Empregador Web.", 
            "Empregador Web", 11));
            
        checklistItems.add(new ChecklistItem(12, 
            "Entregar documentação ao funcionário", 
            "CTPS anotada, TRCT (Recibo), comprovantes de FGTS e Seguro-Desemprego (se houver). Prazo: 10 dias úteis.", 
            "Empregador Web", 12));
        
        // Ordena por ordem
        Collections.sort(checklistItems, (a, b) -> Integer.compare(a.getOrder(), b.getOrder()));
    }
    
    @Override
    public void onItemCheckedChanged(ChecklistItem item, boolean isChecked) {
        item.setCompleted(isChecked);
        saveData();
        updateProgress();
        
        // Alerta se tentar pular ordem
        if (isChecked && !checkOrder(item)) {
            Toast.makeText(this, 
                "⚠️ Atenção: Complete os passos anteriores primeiro!", 
                Toast.LENGTH_LONG).show();
        }
    }
    
    private boolean checkOrder(ChecklistItem currentItem) {
        // Verifica se todos os itens anteriores estão completados
        for (ChecklistItem item : checklistItems) {
            if (item.getOrder() < currentItem.getOrder() && !item.isCompleted()) {
                return false;
            }
        }
        return true;
    }
    
    private void updateProgress() {
        int total = checklistItems.size();
        int completed = 0;
        
        for (ChecklistItem item : checklistItems) {
            if (item.isCompleted()) {
                completed++;
            }
        }
        
        int percentage = (completed * 100) / total;
        progressText.setText(String.format("Progresso: %d/%d (%d%%)", completed, total, percentage));
        
        // Mensagem de conclusão
        if (completed == total) {
            Toast.makeText(this, 
                "✅ Parabéns! Processo de desligamento completo e dentro da conformidade.", 
                Toast.LENGTH_LONG).show();
        }
    }
    
    private void saveData() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        
        Gson gson = new Gson();
        String json = gson.toJson(checklistItems);
        editor.putString(KEY_CHECKLIST, json);
        editor.apply();
    }
    
    private void loadSavedData() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        String json = prefs.getString(KEY_CHECKLIST, null);
        
        if (json != null) {
            Gson gson = new Gson();
            Type type = new TypeToken<ArrayList<ChecklistItem>>(){}.getType();
            List<ChecklistItem> savedItems = gson.fromJson(json, type);
            
            if (savedItems != null && !savedItems.isEmpty()) {
                checklistItems.clear();
                checklistItems.addAll(savedItems);
            }
        }
    }
}
