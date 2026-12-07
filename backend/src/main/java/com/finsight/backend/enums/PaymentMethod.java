package com.finsight.backend.enums;

/**
 * How a transaction was paid, including Malaysian options such as DuitNow and e-wallet.
 */
public enum PaymentMethod {

    CASH,

    DEBIT_CARD,

    CREDIT_CARD,

    BANK_TRANSFER,

    DUITNOW,

    E_WALLET,

    CHEQUE,

    OTHER

}