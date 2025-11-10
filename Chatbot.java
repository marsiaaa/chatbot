import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.Serial;
import javax.swing.*;


class Chatbot extends JFrame {

    @Serial
    private static final long serialVersionUID = 1L;
    private final JTextArea jTextArea = new JTextArea();
    private final JTextField jTextField = new JTextField();
    private final JButton jButton = new JButton();
    private final JLabel jLabel = new JLabel();

    Chatbot() {

        JFrame f = new JFrame();
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
        f.setResizable(false);
        f.setLayout(null);
        f.setSize(700, 560);
        f.getContentPane().setBackground(new Color(76, 5, 20));
        f.setTitle("FEUT ChatBot");

        JScrollPane scrollPane = new JScrollPane(jTextArea);
        scrollPane.setBounds(1, 1, 700, 490);
        scrollPane.setBackground(new Color(76, 5, 20));

        jTextArea.setSize(700, 490);
        jTextArea.setLocation(1, 1);
        jTextArea.setBackground(new Color(76, 5, 20));
        jTextArea.setLineWrap(true);
        jTextArea.setWrapStyleWord(true);

        f.add(scrollPane);

        jTextField.setSize(600, 30);
        jTextField.setLocation(1, 490);
        f.add(jTextField);

       jLabel.setText("SEND");
       jButton.add(jLabel);
       jButton.setSize(100, 30);
       jButton.setLocation(600, 490);
       f.add(jButton);


       jButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (e.getSource() ==jButton) {

                    String text = jTextField.getText().toLowerCase();
                    jTextArea.setForeground(new Color(246, 242, 58));
                    jTextArea.append("\nYou: " + text + "\n\n");
                    jTextField.setText("");
                    if (text.contains("pershendetje") || text.contains("ckm") || text.contains("ckemi") || text.contains("hi") || text.contains("prsh") || text.contains("pershendet")) {
                        replyMeth("Përshëndetje student, si mund të të ndihmoj?");
                    } else if (text.contains("si je")) {
                        replyMeth("Jam shumë mirë. Faleminderit që pyet.");}
                    else if (text.contains("kush je")) {
                            replyMeth("Unë jam asistenti virtual i FEUT. Jam këtu për tju përgjigjur të gjithë pyetjeve që mund të kesh.");
                    }
                    else if (text.contains("regjistrohem ne provim")|| text.contains("regjistrim")) {
                        replyMeth("""
                                Regjistrimin për provimet e sezonit duhet ta bëni nëpërmjet portalit eStudent. Regjistrimi bëhet në faqen Regjistrim në provime > Informacion Studenti.Në faqe shfaqet lista me provimet e çelura për sezonin së bashku me të dhënat kryesore ku përfshihen: Lënda, kreditet , data e provimit , salla , komente dhe statusi.
                                Nëse studenti është regjistruar njëherë në provim atehere statusi është ' i regjistruar' dhe studenti mund të
                                ç’regjistrohet duke klikuar butonin e ç’regjistrimit.""");
                    }
                    else if (text.contains("permiresim")) {
                        replyMeth("""
                                Kërkesa për përmirësim bëhet në faqen Informacion Studenti > Kerkesa per Permiresim. Kjo
                                realizohet duke perzgjedhur lendët që dëshiron të japë për përmirësim dhe duke klikuar butonin ‘Kërko Përmiresim’.Në klikim të butonit të informacionit studenti mund të marë informacion të detajuar në lidhje me proçesin e kërkesave
                                për përmiresim.""");
                    }
                    else if (text.contains("login")|| text.contains("estudent")) {
                        replyMeth("""
                                Për t’u loguar në sistem duhet të klikosh ‘Identifikim nëpërmjet e-albania’, pastaj mund të vendosësh
                                kredencialet e llogarisë tënde në e-albania. Pasi janë plotësuar saktë kredencialet në klikim të butonit “Hyr”
                                ti do mund të logohesh në e-Student.""");
                    }
                    else if (text.contains("notat")|| text.contains("lista notave")|| text.contains("not")) {
                        replyMeth("""
                                Informacionin në lidhje me listën e notave, mund të kërkosh sipas programit studimor, në rastin kur ke
                                ndjekur më shumë se një program. Gjithashtu informacionin mbi notat mund ta kërkosh edhe sipas viteve
                                akademike. Lëndët janë të renditura sipas rendit kronologjik të kryer, gjithashtu në krye të faqes ndodhet dhe mesatarja juaj.""");
                    } else if (text.contains("adresa e shkoll")|| text.contains("hapur")) {
                        replyMeth("""
                                Fakulteti Ekonomik i Universitetit të Tiranës ndodhet në Rrugën Arben Broci 1 1001, Tirana.
                                Orët që Fakulteti është i hapur janë 08:00-20:30 nga e Hëna në të Premte.""");
                    }
                    else if (text.contains("orar")) {
                        replyMeth("""
                                Për cilin orar jeni të interesuar:
                                Orari i semestrit të parë\s
                                Orari i semestrit të dytë""");
                    }
                    else if (text.contains("semestri i par")|| text.contains("semester i par")|| text.contains("semestrin e par")|| text.contains("semestri par")) {
                        replyMeth("""
                                Për orarin e vitit të parë bachelor shkruaj B11
                                Për orarin e vitit të dytë bachelor shkruaj B12
                                Për orarin e vitit të tretë bachelor shkruaj B13
                                Për orarin e vitit të parë master shkruaj M11.
                                Për orarin e vitit të parë master shkruaj M12.\s""");
                    }
                    else if (text.contains("semestri i dyt")|| text.contains("semester i dyt")|| text.contains("semestrin e dyt")|| text.contains("semestri dyt")) {
                        replyMeth("""
                                Për orarin e vitit të parë bachelor shkruaj B21
                                Për orarin e vitit të dytë bachelor shkruaj B22
                                Për orarin e vitit të tretë bachelor shkruaj B23
                                Për orarin e vitit të parë master shkruaj M21.\s""");
                    }
                    else if (text.contains("b11")) {
                        JLabel label = Links.getjLabel("https://docs.google.com/spreadsheets/d/1SHS393RTKoSY0O3FvIZ4fkvKCGJx_wxg/edit#gid=734518262", "Orari Mesimor Viti 1 Bachelor Semestri 1");
                        JOptionPane.showMessageDialog(null, label, "KLIKO ORARIN", JOptionPane.INFORMATION_MESSAGE);
                    }
                    else if (text.contains("b12")) {
                        JLabel label = Links.getjLabel("https://docs.google.com/spreadsheets/d/1BV7wG5FrkLar7_tNrwOfpYG-Nm2MZjH_/edit#gid=1457585586", "Orari Mesimor Viti 2 Bachelor Semestri 1");
                        JOptionPane.showMessageDialog(null, label, "KLIKO ORARIN", JOptionPane.INFORMATION_MESSAGE);
                    }
                    else if (text.contains("b13")) {
                        JLabel label = Links.getjLabel("https://docs.google.com/spreadsheets/d/1SEq-5_MFDiztQwBIwqXFKIxQu67-pS5H/edit#gid=939502711", "Orari Mesimor Viti 3 Bachelor Semestri 1");
                        JOptionPane.showMessageDialog(null, label, "KLIKO ORARIN", JOptionPane.INFORMATION_MESSAGE);
                    }
                    else if (text.contains("m11")) {
                        JLabel label = Links.getjLabel("https://docs.google.com/spreadsheets/d/19F6wIMhmoB56BJczOvVvX79__SnXoF03/edit#gid=1479350960", "Orari Mesimor Viti 1 Master Semestri 1");
                        JOptionPane.showMessageDialog(null, label, "KLIKO ORARIN", JOptionPane.INFORMATION_MESSAGE);
                    }
                    else if (text.contains("m12")) {
                        JLabel label = Links.getjLabel("https://docs.google.com/spreadsheets/d/1sVzVViOq2ZaB5wl9xYCEKt6evrFu4zVT/edit#gid=1213943474", "Orari Mesimor Viti 2 Master Semestri 1");
                        JOptionPane.showMessageDialog(null, label, "KLIKO ORARIN", JOptionPane.INFORMATION_MESSAGE);
                    }
                    else if (text.contains("b21")) {
                        JLabel label = Links.getjLabel("https://docs.google.com/spreadsheets/d/193Bs8uVVeR09na5JulQpoIIathC8yNMH/edit#gid=1532611809", "Orari Mesimor Viti 1 Bachelor Semestri 2");
                        JOptionPane.showMessageDialog(null, label, "KLIKO ORARIN", JOptionPane.INFORMATION_MESSAGE);
                    }
                    else if (text.contains("b22")) {
                        JLabel label = Links.getjLabel("https://docs.google.com/spreadsheets/d/1cDANvVmEjpew1V1gpeJAXj19qs3NFq3_/edit#gid=1056853760", "Orari Mesimor Viti 2 Bachelor Semestri 2");
                        JOptionPane.showMessageDialog(null, label, "KLIKO ORARIN", JOptionPane.INFORMATION_MESSAGE);
                    }
                    else if (text.contains("b23")) {
                        JLabel label = Links.getjLabel("https://docs.google.com/spreadsheets/d/19x8XCBIv9vPX1xCUHRnkp6-lVquW2IFG/edit#gid=1018835570", "Orari Mesimor Viti 3 Bachelor Semestri 2");
                        JOptionPane.showMessageDialog(null, label, "KLIKO ORARIN", JOptionPane.INFORMATION_MESSAGE);
                    }
                    else if (text.contains("m21")) {
                        JLabel label = Links.getjLabel("https://docs.google.com/spreadsheets/d/1DDFR1DCWHNT9cfdipPkqrNVMKlw0fdm-/edit#gid=1998767635", "Orari Mesimor Viti 1 Master Semestri 2");
                        JOptionPane.showMessageDialog(null, label, "KLIKO ORARIN", JOptionPane.INFORMATION_MESSAGE);
                    }
                    else if (text.contains("departamentet")) {
                        String response = ProgrameStudimi.departamentet();
                        replyMeth(response);
                    } else if (text.contains("finances")) {
                        String response = ProgrameStudimi.finance();
                        replyMeth(response);
                    } else if (text.contains("001")) {
                        JLabel label = Links.getjLabel("https://feut.edu.al/fakulteti/departamentet/departamenti-i-finances", "Departmenti i Financës");
                        JOptionPane.showMessageDialog(null, label, "KLIKO DEPARTAMENTIN", JOptionPane.INFORMATION_MESSAGE);
                    } else if (text.contains("ekonomiksit")) {
                        String response = ProgrameStudimi.ekonomiks();
                        replyMeth(response);
                    } else if (text.contains("002")) {
                        JLabel label = Links.getjLabel("https://feut.edu.al/fakulteti/departamentet/departamenti-i-ekonomiksit", "Departmenti i Ekonomiksit");
                        JOptionPane.showMessageDialog(null, label, "KLIKO DEPARTAMENTIN", JOptionPane.INFORMATION_MESSAGE);
                    } else if (text.contains("kontabilitetit")) {
                        String response = ProgrameStudimi.kontabilitet();
                        replyMeth(response);
                    } else if (text.contains("003")) {
                        JLabel label = Links.getjLabel("https://feut.edu.al/fakulteti/departamentet/departamenti-i-kontabilitetit", "Departamenti i Kontabilitetit");
                        JOptionPane.showMessageDialog(null, label, "KLIKO DEPARTAMENTIN", JOptionPane.INFORMATION_MESSAGE);
                    } else if (text.contains("manaxhimit") || text.contains("menaxhimit")) {
                        String response = ProgrameStudimi.manaxhim();
                        replyMeth(response);
                    } else if (text.contains("004")) {
                        JLabel label = Links.getjLabel("https://feut.edu.al/fakulteti/departamentet/departamenti-i-manaxhimit", "Departmenti i Menaxhimit");
                        JOptionPane.showMessageDialog(null, label, "KLIKO DEPARTAMENTIN", JOptionPane.INFORMATION_MESSAGE);
                    } else if (text.contains("marketingut") || text.contains("turizmit")) {
                        String response = ProgrameStudimi.marketing();
                        replyMeth(response);
                    } else if (text.contains("005")) {
                        JLabel label = Links.getjLabel("https://feut.edu.al/fakulteti/departamentet/departamenti-i-marketingut", "Departamenti i Marketing-Turizmit");
                        JOptionPane.showMessageDialog(null, label, "KLIKO DEPARTAMENTIN", JOptionPane.INFORMATION_MESSAGE);
                    } else if (text.contains("statistikes") || text.contains("informatikes")) {
                        String response = ProgrameStudimi.statistike();
                        replyMeth(response);
                    } else if (text.contains("006")) {
                        JLabel label = Links.getjLabel("https://feut.edu.al/fakulteti/departamentet/departamenti-i-statistikes-dhe-informatikes-se-zbatuar", "Departamenti i Statistikës dhe Informatikës së Zbatuar");
                        JOptionPane.showMessageDialog(null, label, "KLIKO DEPARTAMENTIN", JOptionPane.INFORMATION_MESSAGE);
                    } else if (text.contains("bursa")) {
                        replyMeth("""
                                Mundësitë për bursa që FEUT ofron janë:
                                007 Bursa të Ofruara nga Shteti
                                008 Bursa Ndërkombëtare
                                009 Bursa të Ofruara nga Agjenci Kombëtare
                                Shtypni numrin përkatës për secilën bursë për më shumë.""");
                    } else if (text.contains("007")) {
                        String response = Bursa.respond007();
                        replyMeth(response);
                    } else if (text.contains("008")) {
                        String response = Bursa.respond008();
                        replyMeth(response);
                    } else if (text.contains("009")) {
                        String response = Bursa.respond009();
                        replyMeth(response);
                    } else if (text.contains("bachelor")) {
                        String response = ProgrameStudimi.bachelor();
                        replyMeth(response);
                    } else if (text.contains("master")) {
                        String response = ProgrameStudimi.master();
                        replyMeth(response);
                    } else if (text.contains("doktorature")) {
                        String response = ProgrameStudimi.doktorature();
                        replyMeth(response);
                    } else if (text.contains("administrim")) {
                        String response = ProgrameStudimi.administrim();
                        replyMeth(response);
                    } else if (text.contains("010")) {
                        JLabel label = Links.getjLabel("https://feut.edu.al/programe-studimi/bachelor/23-bachelor-ne-administrim-biznes", "Bachelor në Administrim Biznes");
                        JOptionPane.showMessageDialog(null, label, "KLIKO DEGEN", JOptionPane.INFORMATION_MESSAGE);
                    } else if (text.contains("ekonomiks")) {
                        String response = ProgrameStudimi.ekonomiks();
                        replyMeth(response);
                    } else if (text.contains("011")) {
                        JLabel label = Links.getjLabel("https://feut.edu.al/programe-studimi/bachelor/bachelor-ne-ekonomiks", "Bachelor në Ekonomiks");
                        JOptionPane.showMessageDialog(null, label, "KLIKO DEGEN", JOptionPane.INFORMATION_MESSAGE);
                    } else if (text.contains("finance")) {
                        String response = ProgrameStudimi.finance();
                        replyMeth(response);
                    } else if (text.contains("012")) {
                        JLabel label = Links.getjLabel("https://feut.edu.al/programe-studimi/bachelor/bachelor-ne-finance-kontabilitet", "Bachelor në Financë");
                        JOptionPane.showMessageDialog(null, label, "KLIKO DEGEN", JOptionPane.INFORMATION_MESSAGE);
                    } else if (text.contains("informatike ekonomike")) {
                        String response = ProgrameStudimi.informatike();
                        replyMeth(response);
                    } else if (text.contains("013")) {
                        JLabel label = Links.getjLabel("https://feut.edu.al/programe-studimi/bachelor/26-bachelor-ne-informatike-ekonomike", "Bachelor në Informatikë Ekonomike");
                        JOptionPane.showMessageDialog(null, label, "KLIKO DEGEN", JOptionPane.INFORMATION_MESSAGE);
                    } else if (text.contains("master shkencor")) {
                        String response = ProgrameStudimi.masterShkencor();
                        replyMeth(response);
                    } else if (text.contains("014")) {
                        JLabel label = Links.getjLabel("https://feut.edu.al/programe-studimi/master/master-shkencor", "Master Shkencor");
                        JOptionPane.showMessageDialog(null, label, "KLIKO DEGEN", JOptionPane.INFORMATION_MESSAGE);
                    } else if (text.contains("master profesional")) {
                        String response = ProgrameStudimi.masterProfesional();
                        replyMeth(response);
                    } else if (text.contains("015")) {
                        JLabel label = Links.getjLabel("https://feut.edu.al/programe-studimi/master/master-profesional", "Master Profesional");
                        JOptionPane.showMessageDialog(null, label, "KLIKO DEGEN", JOptionPane.INFORMATION_MESSAGE);
                    }
                    else if (text.contains("tarif")) {
                        String response = Informacione.tarifat();
                        replyMeth(response);
                    } else if (text.contains("016")) {
                        JLabel label = Links.getjLabel("https://feut.edu.al/lajmerime/900-mandatet-e-tarifave-te-shkollimit", "Tarifat");
                        JOptionPane.showMessageDialog(null, label, "KLIKO", JOptionPane.INFORMATION_MESSAGE);
                    }
                    else if (text.contains("zyra informacionit") || text.contains("zyra e informacionit")) {
                        String response = Informacione.zyra1();
                        replyMeth(response);
                    }
                    else if (text.contains("sekretari")) {
                        String response = Informacione.zyra2();
                        replyMeth(response);
                    }
                    else if (text.contains("bibliotek")|| text.contains("biblotek")) {
                        String response = Informacione.zyra3();
                        replyMeth(response);
                    }
                    else if (text.contains("qendra e karrieres")|| text.contains("qendra karrieres")|| text.contains("karrier")) {
                        String response = Informacione.zyra4();
                        replyMeth(response);
                    }
                    else if (text.contains("zyra e sherbimeve")|| text.contains("zyra sherbimeve")) {
                        String response = Informacione.zyra5();
                        replyMeth(response);
                    }
                    else if (text.contains("faleminderit")|| text.contains("flm")|| text.contains("rrofsh")) {
                        replyMeth("Jeni të mirëpritur! Nëse keni pyetje të tjera në të ardhmen, mos ngurroni të pyesni.");}
                    else if (text.contains("mirupafshim")|| text.contains("pacim")|| text.contains("bye")) {
                        replyMeth("Mirupafshim! Kujdesuni dhe mos ngurroni të bisedoni me mua sa herë që keni nevojë për ndihmë. \uD83D\uDE0A");}
                    else
                        replyMeth("Nuk e kuptova shumë qartë, a mund ta specifikoni pyetjen tuaj?");
                }
            }
        });
    }
    public void replyMeth(String s) {
        jTextArea.append("FEUT ChatBot: \n" + s + "\n");
    }
}



