/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul3PBO.JawabanTugasNo5;

/**
 *
 * @author YUDDZAYAS
 */
// Rekening Tabungan - Penarikan biasa dengan batas minimal saldo
class RekeningTabungan extends Rekening {
    private static final double SALDO_MINIMAL = 50000;
    
    public RekeningTabungan(String nomorRekening, double saldoAwal) {
        super(nomorRekening, saldoAwal);
    }
    
    @Override
    public void tarik(double jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah penarikan harus positif");
            return;
        }
        
        if (saldo - jumlah >= SALDO_MINIMAL) {
            saldo -= jumlah;
            System.out.println("Tarik Rp" + jumlah + " berhasil. Saldo baru: Rp" + saldo);
        } else {
            System.out.println("Penarikan ditolak! Saldo minimal Rp" + SALDO_MINIMAL + " harus dijaga");
        }
    }
}

// Rekening Giro - Bisa memiliki saldo negatif (overdraft)
class RekeningGiro extends Rekening {
    private static final double BATAS_OVERDRAFT = 1000000;
    
    public RekeningGiro(String nomorRekening, double saldoAwal) {
        super(nomorRekening, saldoAwal);
    }
    
    @Override
    public void tarik(double jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah penarikan harus positif");
            return;
        }
        
        if (saldo - jumlah >= -BATAS_OVERDRAFT) {
            saldo -= jumlah;
            System.out.println("Tarik Rp" + jumlah + " berhasil. Saldo baru: Rp" + saldo);
        } else {
            System.out.println("Penarikan ditolak! Melebihi batas overdraft Rp" + BATAS_OVERDRAFT);
        }
    }
}

// Rekening Deposito - Penarikan sebelum jatuh tempo dikenakan penalty
class RekeningDeposito extends Rekening {
    private boolean jatuhTempo;
    
    public RekeningDeposito(String nomorRekening, double saldoAwal) {
        super(nomorRekening, saldoAwal);
        this.jatuhTempo = false;
    }
    
    public void setJatuhTempo(boolean jatuhTempo) {
        this.jatuhTempo = jatuhTempo;
    }
    
    @Override
    public void tarik(double jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah penarikan harus positif");
            return;
        }
        
        if (jumlah > saldo) {
            System.out.println("Saldo tidak mencukupi");
            return;
        }
        
        if (jatuhTempo) {
            saldo -= jumlah;
            System.out.println("Tarik Rp" + jumlah + " berhasil. Saldo baru: Rp" + saldo);
        } else {
            double penalty = jumlah * 0.1; // 10% penalty
            saldo -= (jumlah + penalty);
            System.out.println("Tarik sebelum jatuh tempo! Penalty Rp" + penalty + 
                             ". Saldo baru: Rp" + saldo);
        }
    }
}