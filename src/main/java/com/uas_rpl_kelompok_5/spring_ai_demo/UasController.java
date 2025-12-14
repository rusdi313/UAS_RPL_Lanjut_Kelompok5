package com.uas_rpl_kelompok_5.spring_ai_demo;

import java.util.Map;

import org.springframework.ai.chat.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UasController {

    private final ChatClient chatClient;

    // Constructor Injection versi stabil
    public UasController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    // ==========================================
    // TUGAS 1a: Hello World (MODIFIKASI HACKER)
    // ==========================================
    @GetMapping("/hello")
    public String helloWorld() {
        // Kita gunakan Text Block (kutip tiga) untuk menaruh ASCII ART
        String hackerAscii = """
---------------------------------------------------------------------
HELLO WORLD! SYSTEM BREACHED BY KELOMPOK 5.
---------------------------------------------------------------------

        .----.
    .--------.  |
    |        |  |    _   _    _    ____ _  _______ ____
    |        |  |   | | | |  / \\  / ___| |/ / ____|  _ \\
    |        |  |   | |_| | / _ \\| |   | ' /|  _| | |_) |
    |        |  |   |  _  |/ ___ \\ |___| . \\| |___|  _ <
    |________|  |   |_| |_/_/   \\_\\____|_|\\_\\_____|_| \\_\\
    |   __   |  |
    |__|  |__|  |     [ INFILTRATION SUCCESSFUL ]
    |        |  |     [ ACCESSING MAINFRAME...  ]
    '________'  |

---------------------------------------------------------------------
            UAS REKAYASA PERANGKAT LUNAK LANJUT
---------------------------------------------------------------------
        """;

        // PENTING: Bungkus dengan tag <pre> agar spasinya tidak berantakan di browser
        // Tambahkan sedikit style CSS biar warnanya hijau ala terminal hacker
        return """
                <body style='background-color: black; color: #00ff00;'>
                    <pre style='font-family: monospace; font-weight: bold;'>
                """ + hackerAscii + "</pre></body>";
    }
    // ==========================================

    // TUGAS 1b: Aplikasi Sederhana (Tanya AI) - Versi Stabil
    @GetMapping("/tanya-ai")
    public Map<String, String> tanyaAi(@RequestParam(defaultValue = "Ceritakan lelucon bapak-bapak") String pertanyaan) {
        // Cara panggil simpel di versi 0.8.1
        String jawaban = chatClient.call(pertanyaan);
        
        return Map.of(
                "pertanyaan", pertanyaan,
                "jawaban", jawaban
        );
    }
}