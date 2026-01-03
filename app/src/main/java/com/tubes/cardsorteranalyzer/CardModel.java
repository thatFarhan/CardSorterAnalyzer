package com.tubes.cardsorteranalyzer;

public class CardModel {
    int id, value;

    public CardModel(int id, int value) {
        this.id = id;
        this.value = value;
    }

    public int getImage(){
        int[] cardImage = new int[52];

        cardImage[0] = R.drawable.diamonds02;
        cardImage[1] = R.drawable.diamonds03;
        cardImage[2] = R.drawable.diamonds04;
        cardImage[3] = R.drawable.diamonds05;
        cardImage[4] = R.drawable.diamonds06;
        cardImage[5] = R.drawable.diamonds07;
        cardImage[6] = R.drawable.diamonds08;
        cardImage[7] = R.drawable.diamonds09;
        cardImage[8] = R.drawable.diamonds10;
        cardImage[9] = R.drawable.diamondsjack;
        cardImage[10] = R.drawable.diamondsqueen;
        cardImage[11] = R.drawable.diamondsking;
        cardImage[12] = R.drawable.diamondsace;

        cardImage[13] = R.drawable.clubs02;
        cardImage[14] = R.drawable.clubs03;
        cardImage[15] = R.drawable.clubs04;
        cardImage[16] = R.drawable.clubs05;
        cardImage[17] = R.drawable.clubs06;
        cardImage[18] = R.drawable.clubs07;
        cardImage[19] = R.drawable.clubs08;
        cardImage[20] = R.drawable.clubs09;
        cardImage[21] = R.drawable.clubs10;
        cardImage[22] = R.drawable.clubsjack;
        cardImage[23] = R.drawable.clubsqueen;
        cardImage[24] = R.drawable.clubsking;
        cardImage[25] = R.drawable.clubsace;

        cardImage[26] = R.drawable.hearts02;
        cardImage[27] = R.drawable.hearts03;
        cardImage[28] = R.drawable.hearts04;
        cardImage[29] = R.drawable.hearts05;
        cardImage[30] = R.drawable.hearts06;
        cardImage[31] = R.drawable.hearts07;
        cardImage[32] = R.drawable.hearts08;
        cardImage[33] = R.drawable.hearts09;
        cardImage[34] = R.drawable.hearts10;
        cardImage[35] = R.drawable.heartsjack;
        cardImage[36] = R.drawable.heartsqueen;
        cardImage[37] = R.drawable.heartsking;
        cardImage[38] = R.drawable.heartsace;

        cardImage[39] = R.drawable.spades02;
        cardImage[40] = R.drawable.spades03;
        cardImage[41] = R.drawable.spades04;
        cardImage[42] = R.drawable.spades05;
        cardImage[43] = R.drawable.spades06;
        cardImage[44] = R.drawable.spades07;
        cardImage[45] = R.drawable.spades08;
        cardImage[46] = R.drawable.spades09;
        cardImage[47] = R.drawable.spades10;
        cardImage[48] = R.drawable.spadesjack;
        cardImage[49] = R.drawable.spadesqueen;
        cardImage[50] = R.drawable.spadesking;
        cardImage[51] = R.drawable.spadesace;

        return cardImage[value];
    }
}
