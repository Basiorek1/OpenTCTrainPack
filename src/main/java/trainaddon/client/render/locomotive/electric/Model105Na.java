//FMT-Marker DFM-1.0

package trainaddon.client.render.locomotive.electric;

import tmt.ModelConverter;
import tmt.ModelRendererTurbo;

/** This file was exported via the (Default) FlansMod Exporter of<br>
 *  FMT (Fex's Modelling Toolbox) v.2.7.7 &copy; 2026 - Fexcraft.net<br>
 *  All rights reserved. For this Model's License contact the Author/Creator.
 */
public class Model105Na extends ModelConverter {

	private int textureX = 512;
	private int textureY = 256;

	public Model105Na(){
		bodyModel = new ModelRendererTurbo[240];
		//
		bodyModel[0] = new ModelRendererTurbo(this, 1, 1, textureX, textureY); // Box 0
		bodyModel[0].addShapeBox(0, 0, 0, 33, 1, 20, 0, 0, 0, -0.35f, 0, 0, -0.35f, 0, 0, -0.35f, 0, 0, -0.35f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f);
		bodyModel[0].setRotationPoint(-16.0f, 6.0f, -10.0f);

		bodyModel[1] = new ModelRendererTurbo(this, 113, 1, textureX, textureY); // Box 4
		bodyModel[1].addBox(0, 0, 0, 29, 2, 20, 0f);
		bodyModel[1].setRotationPoint(-42.0f, 2.0f, -10.0f);

		bodyModel[2] = new ModelRendererTurbo(this, 217, 1, textureX, textureY); // Box 7
		bodyModel[2].addShapeBox(0, 0, 0, 3, 2, 20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.35f, 0, 0, -0.35f, 0, 0, -0.35f, 0, 0, -0.35f);
		bodyModel[2].setRotationPoint(-16.0f, 4.0f, -10.0f);

		bodyModel[3] = new ModelRendererTurbo(this, 265, 1, textureX, textureY); // Box 8
		bodyModel[3].addShapeBox(0, 0, 0, 3, 2, 20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.35f, 0, 0, -0.35f, 0, 0, -0.35f, 0, 0, -0.35f);
		bodyModel[3].setRotationPoint(14.0f, 4.0f, -10.0f);

		bodyModel[4] = new ModelRendererTurbo(this, 1, 1, textureX, textureY); // Box 9
		bodyModel[4].addShapeBox(0, 0, 0, 3, 4, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.35f, 0, 0, -0.35f);
		bodyModel[4].setRotationPoint(-1.0f, 2.0f, 6.0f);

		bodyModel[5] = new ModelRendererTurbo(this, 297, 1, textureX, textureY); // Box 10
		bodyModel[5].addShapeBox(0, 0, 0, 27, 2, 16, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.35f, 0, 0, -0.35f, 0, 0, 0, 0, 0, 0);
		bodyModel[5].setRotationPoint(-13.0f, 4.0f, -10.0f);

		bodyModel[6] = new ModelRendererTurbo(this, 89, 1, textureX, textureY); // Box 11
		bodyModel[6].addShapeBox(0, 0, 0, 10, 2, 2, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0);
		bodyModel[6].setRotationPoint(3.0f, 4.0f, 6.0f);

		bodyModel[7] = new ModelRendererTurbo(this, 193, 1, textureX, textureY); // Box 12
		bodyModel[7].addShapeBox(0, 0, 0, 10, 2, 2, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0);
		bodyModel[7].setRotationPoint(-12.0f, 4.0f, 6.0f);

		bodyModel[8] = new ModelRendererTurbo(this, 369, 1, textureX, textureY); // Box 21
		bodyModel[8].addShapeBox(0, 0, 0, 3, 3, 20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, -1, 0, 0, -1, 0, 0, -1, -1, 0, -1);
		bodyModel[8].setRotationPoint(40.0f, 4.0f, -10.0f);

		bodyModel[9] = new ModelRendererTurbo(this, 417, 1, textureX, textureY); // Box 22
		bodyModel[9].addShapeBox(0, 0, 0, 3, 3, 20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, -1, 0, -0.5f);
		bodyModel[9].setRotationPoint(-19.0f, 4.0f, -10.0f);

		bodyModel[10] = new ModelRendererTurbo(this, 465, 1, textureX, textureY); // Box 24
		bodyModel[10].addShapeBox(0, 0, 0, 3, 3, 20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, -1, 0, -0.5f, -1, 0, -0.5f, 0, 0, -0.5f);
		bodyModel[10].setRotationPoint(17.0f, 4.0f, -10.0f);

		bodyModel[11] = new ModelRendererTurbo(this, 1, 25, textureX, textureY); // Box 25
		bodyModel[11].addShapeBox(0, 0, 0, 3, 3, 20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, 0, -1, -1, 0, -1, 0, 0, -1);
		bodyModel[11].setRotationPoint(-42.0f, 4.0f, -10.0f);

		bodyModel[12] = new ModelRendererTurbo(this, 33, 25, textureX, textureY); // Box 24
		bodyModel[12].addBox(0, 0, 0, 27, 2, 16, 0f);
		bodyModel[12].setRotationPoint(-13.0f, 2.0f, -10.0f);

		bodyModel[13] = new ModelRendererTurbo(this, 145, 97, textureX, textureY); // Box 25
		bodyModel[13].addShapeBox(0, 0, 0, 12, 18, 1, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0);
		bodyModel[13].setRotationPoint(-13.0f, -12.0f, 8.65f);

		bodyModel[14] = new ModelRendererTurbo(this, 145, 97, textureX, textureY); // Box 26
		bodyModel[14].addShapeBox(0, 0, 0, 12, 18, 1, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0);
		bodyModel[14].setRotationPoint(2.0f, -12.0f, 8.65f);

		bodyModel[15] = new ModelRendererTurbo(this, 121, 1, textureX, textureY); // Box 27
		bodyModel[15].addBox(0, 0, 0, 3, 14, 1, 0f);
		bodyModel[15].setRotationPoint(-1.0f, -12.0f, 9.0f);

		bodyModel[16] = new ModelRendererTurbo(this, 105, 25, textureX, textureY); // Box 17
		bodyModel[16].addShapeBox(0, 0, 0, 20, 1, 20, 0, 0, 0, -0.65f, -0.5f, 0, -4.5f, -0.5f, 0, -4.5f, 0, 0, -0.65f, 0, 0, -1, -1, 0, -5.5f, -1, 0, -5.5f, 0, 0, -1);
		bodyModel[16].setRotationPoint(43.0f, 6.0f, -10.0f);

		bodyModel[17] = new ModelRendererTurbo(this, 193, 25, textureX, textureY); // Box 32
		bodyModel[17].addShapeBox(0, 0, 0, 20, 1, 20, 0, -0.5f, 0, -4.5f, 0, 0, -0.65f, 0, 0, -0.65f, -0.5f, 0, -4.5f, -1, 0, -5.5f, 0, 0, -1, 0, 0, -1, -1, 0, -5.5f);
		bodyModel[17].setRotationPoint(-62.0f, 6.0f, -10.0f);

		bodyModel[18] = new ModelRendererTurbo(this, 225, 1, textureX, textureY); // Box 36
		bodyModel[18].addShapeBox(0, 0, 0, 1, 2, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.15f, 0, 0, 0, 0, 0, 0, 0, 0, -0.65f, 0, 0, -0.85f);
		bodyModel[18].setRotationPoint(-43.0f, 4.0f, 6.0f);

		bodyModel[19] = new ModelRendererTurbo(this, 257, 25, textureX, textureY); // Box 46
		bodyModel[19].addBox(0, 0, 0, 27, 3, 1, 0f);
		bodyModel[19].setRotationPoint(-13.0f, -15.0f, 9.0f);

		bodyModel[20] = new ModelRendererTurbo(this, 321, 25, textureX, textureY); // Box 48
		bodyModel[20].addBox(0, 0, 0, 29, 6, 1, 0f);
		bodyModel[20].setRotationPoint(-42.0f, -4.0f, 9.0f);

		bodyModel[21] = new ModelRendererTurbo(this, 385, 25, textureX, textureY); // Box 50
		bodyModel[21].addBox(0, 0, 0, 29, 1, 1, 0f);
		bodyModel[21].setRotationPoint(-42.0f, -15.0f, 9.0f);

		bodyModel[22] = new ModelRendererTurbo(this, 297, 1, textureX, textureY); // Box 51
		bodyModel[22].addBox(0, 0, 0, 1, 10, 1, 0f);
		bodyModel[22].setRotationPoint(-14.0f, -14.0f, 9.0f);

		bodyModel[23] = new ModelRendererTurbo(this, 377, 1, textureX, textureY); // Box 52
		bodyModel[23].addBox(0, 0, 0, 2, 10, 1, 0f);
		bodyModel[23].setRotationPoint(-29.0f, -14.0f, 9.0f);

		bodyModel[24] = new ModelRendererTurbo(this, 1, 57, textureX, textureY); // Box 53
		bodyModel[24].addBox(0, 0, 0, 13, 10, 0, 0f);
		bodyModel[24].setRotationPoint(-42.0f, -14.0f, 9.5f);

		bodyModel[25] = new ModelRendererTurbo(this, 1, 57, textureX, textureY); // Box 54
		bodyModel[25].addBox(0, 0, 0, 13, 10, 0, 0f);
		bodyModel[25].setRotationPoint(-27.0f, -14.0f, 9.5f);

		bodyModel[26] = new ModelRendererTurbo(this, 449, 25, textureX, textureY); // Box 55
		bodyModel[26].addBox(0, 0, 0, 29, 6, 1, 0f);
		bodyModel[26].setRotationPoint(14.0f, -4.0f, 9.0f);

		bodyModel[27] = new ModelRendererTurbo(this, 369, 1, textureX, textureY); // Box 56
		bodyModel[27].addBox(0, 0, 0, 1, 10, 1, 0f);
		bodyModel[27].setRotationPoint(14.0f, -14.0f, 9.0f);

		bodyModel[28] = new ModelRendererTurbo(this, 257, 33, textureX, textureY); // Box 57
		bodyModel[28].addBox(0, 0, 0, 29, 1, 1, 0f);
		bodyModel[28].setRotationPoint(14.0f, -15.0f, 9.0f);

		bodyModel[29] = new ModelRendererTurbo(this, 1, 57, textureX, textureY); // Box 58
		bodyModel[29].addBox(0, 0, 0, 13, 10, 0, 0f);
		bodyModel[29].setRotationPoint(15.0f, -14.0f, 9.5f);

		bodyModel[30] = new ModelRendererTurbo(this, 377, 1, textureX, textureY); // Box 59
		bodyModel[30].addBox(0, 0, 0, 2, 10, 1, 0f);
		bodyModel[30].setRotationPoint(28.0f, -14.0f, 9.0f);

		bodyModel[31] = new ModelRendererTurbo(this, 1, 57, textureX, textureY); // Box 60
		bodyModel[31].addBox(0, 0, 0, 13, 10, 0, 0f);
		bodyModel[31].setRotationPoint(30.0f, -14.0f, 9.5f);

		bodyModel[32] = new ModelRendererTurbo(this, 257, 41, textureX, textureY); // Box 68
		bodyModel[32].addShapeBox(0, 0, 0, 85, 1, 20, 0, 0, 0, -0.4f, 0, 0, -0.4f, 0, 0, -0.4f, 0, 0, -0.4f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[32].setRotationPoint(-42.0f, -16.0f, -10.0f);

		bodyModel[33] = new ModelRendererTurbo(this, 321, 33, textureX, textureY); // Box 73
		bodyModel[33].addBox(0, 0, 0, 85, 6, 1, 0f);
		bodyModel[33].setRotationPoint(-42.0f, -4.0f, -10.0f);

		bodyModel[34] = new ModelRendererTurbo(this, 1, 57, textureX, textureY); // Box 74
		bodyModel[34].addBox(0, 0, 0, 13, 10, 0, 0f);
		bodyModel[34].setRotationPoint(-42.0f, -14.0f, -9.5f);

		bodyModel[35] = new ModelRendererTurbo(this, 1, 49, textureX, textureY); // Box 75
		bodyModel[35].addBox(0, 0, 0, 85, 1, 1, 0f);
		bodyModel[35].setRotationPoint(-42.0f, -15.0f, -10.0f);

		bodyModel[36] = new ModelRendererTurbo(this, 505, 1, textureX, textureY); // Box 77
		bodyModel[36].addBox(0, 0, 0, 2, 10, 1, 0f);
		bodyModel[36].setRotationPoint(-29.0f, -14.0f, -10.0f);

		bodyModel[37] = new ModelRendererTurbo(this, 1, 57, textureX, textureY); // Box 78
		bodyModel[37].addBox(0, 0, 0, 13, 10, 0, 0f);
		bodyModel[37].setRotationPoint(15.0f, -14.0f, -9.5f);

		bodyModel[38] = new ModelRendererTurbo(this, 1, 57, textureX, textureY); // Box 79
		bodyModel[38].addBox(0, 0, 0, 13, 10, 0, 0f);
		bodyModel[38].setRotationPoint(-27.0f, -14.0f, -9.5f);

		bodyModel[39] = new ModelRendererTurbo(this, 505, 1, textureX, textureY); // Box 80
		bodyModel[39].addBox(0, 0, 0, 2, 10, 1, 0f);
		bodyModel[39].setRotationPoint(-14.0f, -14.0f, -10.0f);

		bodyModel[40] = new ModelRendererTurbo(this, 1, 57, textureX, textureY); // Box 81
		bodyModel[40].addShapeBox(0, 0, 0, 13, 10, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0);
		bodyModel[40].setRotationPoint(-12.0f, -14.0f, -9.5f);

		bodyModel[41] = new ModelRendererTurbo(this, 225, 9, textureX, textureY); // Box 82
		bodyModel[41].addBox(0, 0, 0, 1, 10, 1, 0f);
		bodyModel[41].setRotationPoint(0.0f, -14.0f, -10.0f);

		bodyModel[42] = new ModelRendererTurbo(this, 1, 57, textureX, textureY); // Box 83
		bodyModel[42].addBox(0, 0, 0, 13, 10, 0, 0f);
		bodyModel[42].setRotationPoint(1.0f, -14.0f, -9.5f);

		bodyModel[43] = new ModelRendererTurbo(this, 505, 1, textureX, textureY); // Box 84
		bodyModel[43].addBox(0, 0, 0, 2, 10, 1, 0f);
		bodyModel[43].setRotationPoint(13.0f, -14.0f, -10.0f);

		bodyModel[44] = new ModelRendererTurbo(this, 505, 1, textureX, textureY); // Box 85
		bodyModel[44].addBox(0, 0, 0, 2, 10, 1, 0f);
		bodyModel[44].setRotationPoint(28.0f, -14.0f, -10.0f);

		bodyModel[45] = new ModelRendererTurbo(this, 1, 57, textureX, textureY); // Box 86
		bodyModel[45].addBox(0, 0, 0, 13, 10, 0, 0f);
		bodyModel[45].setRotationPoint(30.0f, -14.0f, -9.5f);

		bodyModel[46] = new ModelRendererTurbo(this, 185, 25, textureX, textureY); // Box 92
		bodyModel[46].addBox(0, 0, 0, 1, 4, 12, 0f);
		bodyModel[46].setRotationPoint(-43.0f, 2.0f, -6.0f);

		bodyModel[47] = new ModelRendererTurbo(this, 9, 57, textureX, textureY); // Box 100
		bodyModel[47].addBox(0, 0, 0, 29, 2, 20, 0f);
		bodyModel[47].setRotationPoint(14.0f, 2.0f, -10.0f);

		bodyModel[48] = new ModelRendererTurbo(this, 89, 57, textureX, textureY); // Box 124
		bodyModel[48].addShapeBox(0, 0, 0, 20, 1, 14, 0, -0.4f, 0, -0.4f, -0.4f, 0, -0.4f, -0.4f, 0, -0.4f, -0.4f, 0, -0.4f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[48].setRotationPoint(-39.0f, -17.0f, -7.0f);

		bodyModel[49] = new ModelRendererTurbo(this, 161, 57, textureX, textureY); // Box 125
		bodyModel[49].addBox(0, 0, 0, 1, 17, 1, 0f);
		bodyModel[49].setRotationPoint(0.0f, -15.0f, 4.0f);

		bodyModel[50] = new ModelRendererTurbo(this, 105, 25, textureX, textureY); // Box 126
		bodyModel[50].addBox(0, 0, 0, 1, 1, 4, 0f);
		bodyModel[50].setRotationPoint(0.0f, -7.0f, 5.0f);

		bodyModel[51] = new ModelRendererTurbo(this, 105, 25, textureX, textureY); // Box 127
		bodyModel[51].addBox(0, 0, 0, 1, 1, 4, 0f);
		bodyModel[51].setRotationPoint(-14.0f, -7.0f, 5.0f);

		bodyModel[52] = new ModelRendererTurbo(this, 169, 57, textureX, textureY); // Box 128
		bodyModel[52].addBox(0, 0, 0, 1, 17, 1, 0f);
		bodyModel[52].setRotationPoint(-14.0f, -15.0f, 4.0f);

		bodyModel[53] = new ModelRendererTurbo(this, 473, 57, textureX, textureY); // Box 129
		bodyModel[53].addBox(0, 0, 0, 1, 17, 1, 0f);
		bodyModel[53].setRotationPoint(14.0f, -15.0f, 4.0f);

		bodyModel[54] = new ModelRendererTurbo(this, 105, 25, textureX, textureY); // Box 130
		bodyModel[54].addBox(0, 0, 0, 1, 1, 4, 0f);
		bodyModel[54].setRotationPoint(14.0f, -7.0f, 5.0f);

		bodyModel[55] = new ModelRendererTurbo(this, 177, 65, textureX, textureY); // Box 131
		bodyModel[55].addBox(0, 0, 0, 27, 1, 1, 0f);
		bodyModel[55].setRotationPoint(15.0f, -13.0f, 4.0f);

		bodyModel[56] = new ModelRendererTurbo(this, 481, 57, textureX, textureY); // Box 132
		bodyModel[56].addBox(0, 0, 0, 1, 17, 1, 0f);
		bodyModel[56].setRotationPoint(-42.0f, -15.0f, 4.0f);

		bodyModel[57] = new ModelRendererTurbo(this, 489, 57, textureX, textureY); // Box 135
		bodyModel[57].addBox(0, 0, 0, 1, 17, 1, 0f);
		bodyModel[57].setRotationPoint(42.0f, -15.0f, 4.0f);

		bodyModel[58] = new ModelRendererTurbo(this, 497, 57, textureX, textureY); // Box 136
		bodyModel[58].addBox(0, 0, 0, 1, 17, 1, 0f);
		bodyModel[58].setRotationPoint(42.0f, -15.0f, -5.0f);

		bodyModel[59] = new ModelRendererTurbo(this, 201, 25, textureX, textureY); // Box 137
		bodyModel[59].addBox(0, 0, 0, 1, 3, 1, 0f);
		bodyModel[59].setRotationPoint(14.0f, -15.0f, -5.0f);

		bodyModel[60] = new ModelRendererTurbo(this, 241, 65, textureX, textureY); // Box 138
		bodyModel[60].addBox(0, 0, 0, 27, 1, 1, 0f);
		bodyModel[60].setRotationPoint(15.0f, -13.0f, -5.0f);

		bodyModel[61] = new ModelRendererTurbo(this, 33, 33, textureX, textureY); // Box 139
		bodyModel[61].addBox(0, 0, 0, 1, 3, 1, 0f);
		bodyModel[61].setRotationPoint(-14.0f, -15.0f, -5.0f);

		bodyModel[62] = new ModelRendererTurbo(this, 305, 65, textureX, textureY); // Box 140
		bodyModel[62].addBox(0, 0, 0, 27, 1, 1, 0f);
		bodyModel[62].setRotationPoint(-13.0f, -13.0f, -5.0f);

		bodyModel[63] = new ModelRendererTurbo(this, 505, 57, textureX, textureY); // Box 141
		bodyModel[63].addBox(0, 0, 0, 1, 17, 1, 0f);
		bodyModel[63].setRotationPoint(-42.0f, -15.0f, -5.0f);

		bodyModel[64] = new ModelRendererTurbo(this, 369, 65, textureX, textureY); // Box 142
		bodyModel[64].addBox(0, 0, 0, 27, 1, 1, 0f);
		bodyModel[64].setRotationPoint(-41.0f, -13.0f, -5.0f);

		bodyModel[65] = new ModelRendererTurbo(this, 89, 73, textureX, textureY); // Box 143
		bodyModel[65].addBox(0, 0, 0, 27, 1, 1, 0f);
		bodyModel[65].setRotationPoint(-41.0f, -13.0f, 4.0f);

		bodyModel[66] = new ModelRendererTurbo(this, 89, 57, textureX, textureY); // Box 133
		bodyModel[66].addShapeBox(0, 0, 0, 1, 6, 2, 0, -0.5f, 0, -0.25f, 0, 0, -0.25f, 0, 0, -0.25f, -0.5f, 0, -0.25f, -5.5f, 0, -0.25f, 5, 0, -0.25f, 5, 0, -0.25f, -5.5f, 0, -0.25f);
		bodyModel[66].setRotationPoint(-35.0f, -23.0f, -1.0f);

		bodyModel[67] = new ModelRendererTurbo(this, 41, 33, textureX, textureY); // Box 134
		bodyModel[67].addShapeBox(0, 0, 0, 1, 6, 1, 0, -5, 0, 3.5f, 5, 0, 3.5f, 5, 0, -3.5f, -5, 0, -3.5f, -0.25f, 0, -0.75f, -0.25f, 0, -0.75f, -0.25f, 0, 0.5f, -0.25f, 0, 0.5f);
		bodyModel[67].setRotationPoint(-34.75f, -29.0f, -1.5f);

		bodyModel[68] = new ModelRendererTurbo(this, 417, 65, textureX, textureY); // Box 136
		bodyModel[68].addShapeBox(0, 0, 0, 2, 1, 16, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[68].setRotationPoint(-30.5f, -30.0f, -8.0f);

		bodyModel[69] = new ModelRendererTurbo(this, 121, 17, textureX, textureY); // Box 138
		bodyModel[69].addShapeBox(0, 0, 0, 2, 1, 1, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -1.5f, 0, 0, -1.5f, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 1, 0);
		bodyModel[69].setRotationPoint(-30.5f, -30.0f, 8.0f);

		bodyModel[70] = new ModelRendererTurbo(this, 169, 73, textureX, textureY); // Box 112
		bodyModel[70].addShapeBox(0, 0, 0, 11, 4, 8, 0, 1, 0, 0.75f, 0, 0, 2, 0, 0, 2, 1, 0, 0, 1, 0, 0.75f, 0, 0, 2, 0, 0, 2, 1, 0, 0);
		bodyModel[70].setRotationPoint(-54.0f, 2.0f, -4.0f);

		bodyModel[71] = new ModelRendererTurbo(this, 113, 33, textureX, textureY); // Box 117
		bodyModel[71].addShapeBox(0, 0, 0, 1, 2, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.15f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.15f);
		bodyModel[71].setRotationPoint(-43.0f, 2.0f, 6.0f);

		bodyModel[72] = new ModelRendererTurbo(this, 497, 33, textureX, textureY); // Box 118
		bodyModel[72].addShapeBox(0, 0, 0, 1, 2, 4, 0, 0, 0, -0.15f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.85f, 0, 0, -0.65f, 0, 0, 0, 0, 0, 0);
		bodyModel[72].setRotationPoint(-43.0f, 4.0f, -10.0f);

		bodyModel[73] = new ModelRendererTurbo(this, 473, 49, textureX, textureY); // Box 119
		bodyModel[73].addShapeBox(0, 0, 0, 1, 2, 4, 0, 0, 0, -0.15f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.15f, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[73].setRotationPoint(-43.0f, 2.0f, -10.0f);

		bodyModel[74] = new ModelRendererTurbo(this, 201, 73, textureX, textureY); // Box 120
		bodyModel[74].addShapeBox(0, 0, 0, 18, 2, 1, 0, 0.75f, 0, 0, 0, 0, 3.85f, 0, 0, 0, 0.75f, 0, 1, 0.5f, 0, -0.5f, 0, 0, 3.15f, 0, 0, 0, 0.5f, 0, 1);
		bodyModel[74].setRotationPoint(-61.0f, 4.0f, -6.0f);

		bodyModel[75] = new ModelRendererTurbo(this, 241, 73, textureX, textureY); // Box 122
		bodyModel[75].addShapeBox(0, 0, 0, 18, 2, 1, 0, 1, 0, 0, 0, 0, 3.85f, 0, 0, -1, 1, 0, 1, 0.75f, 0, 0, 0, 0, 3.85f, 0, 0, 0, 0.75f, 0, 1);
		bodyModel[75].setRotationPoint(-61.0f, 2.0f, -6.0f);

		bodyModel[76] = new ModelRendererTurbo(this, 449, 17, textureX, textureY); // Box 124
		bodyModel[76].addShapeBox(0, 0, 0, 5, 2, 1, 0, 0.75f, 0, 1, 1, 0, 1, 0, 0, 1.2f, 0.75f, 0, 0, 0.5f, 0, 1, 1, 0, 1, 0, 0, 0.6f, 0.5f, 0, -0.5f);
		bodyModel[76].setRotationPoint(-61.0f, 4.0f, 5.0f);

		bodyModel[77] = new ModelRendererTurbo(this, 441, 65, textureX, textureY); // Box 125
		bodyModel[77].addShapeBox(0, 0, 0, 6, 4, 8, 0, 1, 0, 0, 0, 0, 0.75f, 0, 0, 0, 1, 0, 0, 0.5f, 0, 0, 0, 0, 0.75f, 0, 0, 0, 0.5f, 0, 0);
		bodyModel[77].setRotationPoint(-61.0f, 2.0f, -4.0f);

		bodyModel[78] = new ModelRendererTurbo(this, 145, 57, textureX, textureY); // Box 126
		bodyModel[78].addShapeBox(0, 0, 0, 1, 2, 4, 0, -1, 0, 0, 0, 0, 0, 0, 0, -0.15f, 0, 0, -0.35f, -1, 0, 0, 0, 0, 0, 0, 0, -0.85f, 0, 0, -1.05f);
		bodyModel[78].setRotationPoint(-44.0f, 4.0f, 6.0f);

		bodyModel[79] = new ModelRendererTurbo(this, 201, 57, textureX, textureY); // Box 127
		bodyModel[79].addShapeBox(0, 0, 0, 1, 2, 4, 0, -1, 0, 0, 0, 0, 0, 0, 0, -0.15f, 0, 0, -0.35f, -1, 0, 0, 0, 0, 0, 0, 0, -0.15f, 0, 0, -0.35f);
		bodyModel[79].setRotationPoint(-44.0f, 2.0f, 6.0f);

		bodyModel[80] = new ModelRendererTurbo(this, 465, 17, textureX, textureY); // Box 128
		bodyModel[80].addShapeBox(0, 0, 0, 5, 2, 1, 0, 1, 0, 1, 1, 0, 1, 0, 0, 1.2f, 1, 0, 0, 0.75f, 0, 1, 1, 0, 1, 0, 0, 1.2f, 0.75f, 0, 0);
		bodyModel[80].setRotationPoint(-61.0f, 2.0f, 5.0f);

		bodyModel[81] = new ModelRendererTurbo(this, 89, 1, textureX, textureY); // Box 130
		bodyModel[81].addShapeBox(0, 0, 0, 10, 2, 2, 0, 0.5f, 0, 0, 0, 0, -1.5f, -1, 0, 1.5f, 0, 0, 0, 0.5f, 0, 0, 0, 0, -1.5f, -1, 0, 1.5f, 0, 0, 0);
		bodyModel[81].setRotationPoint(-54.0f, 4.0f, 4.0f);

		bodyModel[82] = new ModelRendererTurbo(this, 145, 73, textureX, textureY); // Box 131
		bodyModel[82].addBox(0, 0, 0, 1, 6, 8, 0f);
		bodyModel[82].setRotationPoint(-62.0f, -4.0f, -4.0f);

		bodyModel[83] = new ModelRendererTurbo(this, 0, 109, textureX, textureY); // Box 132
		bodyModel[83].addShapeBox(0, 0, 0, 18, 1, 1, 0, -0.5f, 0, 0, 0, 0, 3.85f, 0, 0, -4, -0.5f, 0, 0, -0.4f, 0, 0, 0, 0, 3.85f, 0, 0, -4, -0.4f, 0, 0);
		bodyModel[83].setRotationPoint(-61.0f, -15.0f, -6.0f);

		bodyModel[84] = new ModelRendererTurbo(this, 1, 73, textureX, textureY); // Box 134
		bodyModel[84].addShapeBox(0, 0, 0, 1, 17, 1, 0, 0, 0, -0.15f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.15f, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[84].setRotationPoint(-43.0f, -15.0f, -10.0f);

		bodyModel[85] = new ModelRendererTurbo(this, 361, 73, textureX, textureY); // Box 135
		bodyModel[85].addShapeBox(0, 0, 0, 1, 17, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.15f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.15f);
		bodyModel[85].setRotationPoint(-43.0f, -15.0f, 9.0f);

		bodyModel[86] = new ModelRendererTurbo(this, 441, 65, textureX, textureY); // Box 136
		bodyModel[86].addShapeBox(0, 0, 0, 1, 6, 1, 0, 0, 0, 0, 0, 0, 0.2f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.2f, 0, 0, 0, 0, 0, 0);
		bodyModel[86].setRotationPoint(-62.0f, -4.0f, -5.0f);

		bodyModel[87] = new ModelRendererTurbo(this, 369, 73, textureX, textureY); // Box 137
		bodyModel[87].addShapeBox(0, 0, 0, 5, 10, 1, 0, -1.4f, 0, 0, -2.5f, 0, 0.25f, -2.5f, 0, -0.46f, -1.4f, 0, -0.5f, 0, 0, 0, -4, 0, 0.2f, -4, 0, -0.21f, 0, 0, -0.5f);
		bodyModel[87].setRotationPoint(-62.0f, -14.0f, -6.0f);

		bodyModel[88] = new ModelRendererTurbo(this, 385, 73, textureX, textureY); // Box 138
		bodyModel[88].addShapeBox(0, 0, 0, 19, 6, 1, 0, 0, 0, 0, 0, 0, 3.85f, 0, 0, -4, 0, 0, 0, 0, 0, 0, 0, 0, 3.85f, 0, 0, -4, 0, 0, 0);
		bodyModel[88].setRotationPoint(-62.0f, -4.0f, -6.0f);

		bodyModel[89] = new ModelRendererTurbo(this, 465, 65, textureX, textureY); // Box 140
		bodyModel[89].addShapeBox(0, 0, 0, 1, 6, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.2f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.2f, 0, 0, 0);
		bodyModel[89].setRotationPoint(-62.0f, -4.0f, 4.0f);

		bodyModel[90] = new ModelRendererTurbo(this, 9, 81, textureX, textureY); // Box 141
		bodyModel[90].addShapeBox(0, 0, 0, 7, 6, 1, 0, 0, 0, 0, -0.7f, 0, -1.45f, -1, 0, 1.2f, 0, 0, 0, 0, 0, 0, -0.75f, 0, -1.45f, -1, 0, 1.2f, 0, 0, 0);
		bodyModel[90].setRotationPoint(-62.0f, -4.0f, 5.0f);

		bodyModel[91] = new ModelRendererTurbo(this, 33, 81, textureX, textureY); // Box 144
		bodyModel[91].addShapeBox(0, 0, 0, 19, 1, 1, 0, -1.5f, 0, 0, 0, 0, -4, 0, 0, 3.85f, -1.5f, 0, 0, -1.4f, 0, 0, 0, 0, -4, 0, 0, 3.85f, -1.4f, 0, 0);
		bodyModel[91].setRotationPoint(-62.0f, -15.0f, 5.0f);

		bodyModel[92] = new ModelRendererTurbo(this, 80, 81, textureX, textureY); // Box 145
		bodyModel[92].addShapeBox(0, 0, 0, 1, 16, 1, 0, -0.18f, 0, 0, 0, 0, 0, 0, 0, -0.15f, 0, 0, -0.35f, -0.18f, 0, 0, 0, 0, 0, 0, 0, -0.15f, 0, 0, -0.35f);
		bodyModel[92].setRotationPoint(-44.0f, -14.0f, 9.0f);

		bodyModel[93] = new ModelRendererTurbo(this, 89, 81, textureX, textureY); // Box 147
		bodyModel[93].addShapeBox(0, 0, 0, 1, 10, 1, 0, 0, 0, -0.15f, 0, 0, 0.1f, 0, 0, -0.1f, 0, 0, 0.1f, 0, 0, 0, 0, 0, 0.2f, 0, 0, -0.25f, 0, 0, 0);
		bodyModel[93].setRotationPoint(-57.0f, -14.0f, -7.0f);

		bodyModel[94] = new ModelRendererTurbo(this, 97, 81, textureX, textureY); // Box 148
		bodyModel[94].addShapeBox(0, 0, 0, 5, 10, 1, 0, -1.4f, 0, -0.5f, -3, 0, -0.46f, -3, 0, 0.2f, -1.4f, 0, 0, 0, 0, -0.5f, -4, 0, -0.21f, -4, 0, 0.2f, 0, 0, 0);
		bodyModel[94].setRotationPoint(-62.0f, -14.0f, 5.0f);

		bodyModel[95] = new ModelRendererTurbo(this, 113, 81, textureX, textureY); // Box 149
		bodyModel[95].addShapeBox(0, 0, 0, 1, 10, 1, 0, 0, 0, 0.1f, 0.3f, 0, -0.2f, 0, 0, 0.1f, 0, 0, -0.15f, 0, 0, -0.15f, 0.3f, 0, -0.45f, 0, 0, 0.2f, 0, 0, 0);
		bodyModel[95].setRotationPoint(-57.0f, -14.0f, 6.0f);

		bodyModel[96] = new ModelRendererTurbo(this, 1, 57, textureX, textureY); // Box 150
		bodyModel[96].addShapeBox(0, 0, 0, 13, 10, 0, 0, 0, 0, -3, 0, 0, 0, 0, 0, 0, 0, 0, 3, 0, 0, -2.75f, 0, 0, 0, 0, 0, 0, 0, 0, 2.75f);
		bodyModel[96].setRotationPoint(-56.0f, -14.0f, -9.5f);

		bodyModel[97] = new ModelRendererTurbo(this, 145, 97, textureX, textureY); // Box 151
		bodyModel[97].addShapeBox(0, 0, 0, 12, 18, 1, 0, 0, 0, -0.5f, 0.15f, 0, -3, 0, 0, 2.5f, 0, 0, 0, 0, 0, -0.5f, 0.15f, 0, -3, 0, 0, 2.5f, 0, 0, 0);
		bodyModel[97].setRotationPoint(-56.0f, -12.0f, 6.0f);

		bodyModel[98] = new ModelRendererTurbo(this, 249, 81, textureX, textureY); // Box 152
		bodyModel[98].addShapeBox(0, 0, 0, 19, 1, 20, 0, -0.7f, 0, -4.4f, 0, 0, -0.4f, 0, 0, -0.4f, -0.7f, 0, -4.4f, -0.5f, 0, -4, 0, 0, 0, 0, 0, 0, -0.5f, 0, -4);
		bodyModel[98].setRotationPoint(-61.0f, -16.0f, -10.0f);

		bodyModel[99] = new ModelRendererTurbo(this, 17, 81, textureX, textureY); // Box 153
		bodyModel[99].addShapeBox(0, 0, 0, 1, 1, 10, 0, 0, 0, 0, 0, 0, 0.22f, 0, 0, 0.22f, 0, 0, 0, 0.09f, 0, 0, -0.09f, 0, 0.22f, -0.09f, 0, 0.22f, 0.09f, 0, 0);
		bodyModel[99].setRotationPoint(-60.5f, -15.0f, -5.0f);

		bodyModel[100] = new ModelRendererTurbo(this, 313, 81, textureX, textureY); // Box 154
		bodyModel[100].addShapeBox(0, 0, 0, 12, 2, 1, 0, -0.31f, 0, -0.21f, 0.2f, 0, -3, 0, 0, 2.65f, 0, 0, 0.1f, -0.31f, 0, -0.25f, 0.2f, 0, -3, 0, 0, 2.65f, 0, 0, 0.12f);
		bodyModel[100].setRotationPoint(-56.0f, -14.0f, 6.0f);

		bodyModel[101] = new ModelRendererTurbo(this, 113, 81, textureX, textureY); // Box 155
		bodyModel[101].addBox(0, 0, 0, 1, 4, 12, 0f);
		bodyModel[101].setRotationPoint(43.0f, 2.0f, -6.0f);

		bodyModel[102] = new ModelRendererTurbo(this, 233, 57, textureX, textureY); // Box 156
		bodyModel[102].addShapeBox(0, 0, 0, 1, 2, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.15f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.85f, 0, 0, -0.65f);
		bodyModel[102].setRotationPoint(43.0f, 4.0f, 6.0f);

		bodyModel[103] = new ModelRendererTurbo(this, 233, 65, textureX, textureY); // Box 157
		bodyModel[103].addShapeBox(0, 0, 0, 1, 2, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.15f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.15f, 0, 0, 0);
		bodyModel[103].setRotationPoint(43.0f, 2.0f, 6.0f);

		bodyModel[104] = new ModelRendererTurbo(this, 297, 65, textureX, textureY); // Box 158
		bodyModel[104].addShapeBox(0, 0, 0, 1, 2, 4, 0, 0, 0, 0, 0, 0, -0.15f, 0, 0, 0, 0, 0, 0, 0, 0, -0.65f, 0, 0, -0.85f, 0, 0, 0, 0, 0, 0);
		bodyModel[104].setRotationPoint(43.0f, 4.0f, -10.0f);

		bodyModel[105] = new ModelRendererTurbo(this, 361, 65, textureX, textureY); // Box 159
		bodyModel[105].addShapeBox(0, 0, 0, 1, 2, 4, 0, 0, 0, 0, 0, 0, -0.15f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.15f, 0, 0, 0, 0, 0, 0);
		bodyModel[105].setRotationPoint(43.0f, 2.0f, -10.0f);

		bodyModel[106] = new ModelRendererTurbo(this, 377, 81, textureX, textureY); // Box 160
		bodyModel[106].addShapeBox(0, 0, 0, 6, 4, 8, 0, 0, 0, 0.75f, 1, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0.75f, 0.5f, 0, 0, 0.5f, 0, 0, 0, 0, 0);
		bodyModel[106].setRotationPoint(56.0f, 2.0f, -4.0f);

		bodyModel[107] = new ModelRendererTurbo(this, 449, 81, textureX, textureY); // Box 161
		bodyModel[107].addShapeBox(0, 0, 0, 11, 4, 8, 0, 0, 0, 2, 1, 0, 0.75f, 1, 0, 0, 0, 0, 2, 0, 0, 2, 1, 0, 0.75f, 1, 0, 0, 0, 0, 2);
		bodyModel[107].setRotationPoint(44.0f, 2.0f, -4.0f);

		bodyModel[108] = new ModelRendererTurbo(this, 497, 17, textureX, textureY); // Box 162
		bodyModel[108].addShapeBox(0, 0, 0, 5, 2, 1, 0, 1, 0, 1, 0.75f, 0, 1, 0.75f, 0, 0, 0, 0, 1.2f, 1, 0, 1, 0.5f, 0, 1, 0.5f, 0, -0.5f, 0, 0, 0.6f);
		bodyModel[108].setRotationPoint(57.0f, 4.0f, 5.0f);

		bodyModel[109] = new ModelRendererTurbo(this, 169, 41, textureX, textureY); // Box 164
		bodyModel[109].addShapeBox(0, 0, 0, 5, 2, 1, 0, 1, 0, 1, 1, 0, 1, 1, 0, 0, 0, 0, 1.2f, 1, 0, 1, 0.75f, 0, 1, 0.75f, 0, 0, 0, 0, 1.2f);
		bodyModel[109].setRotationPoint(57.0f, 2.0f, 5.0f);

		bodyModel[110] = new ModelRendererTurbo(this, 129, 89, textureX, textureY); // Box 166
		bodyModel[110].addShapeBox(0, 0, 0, 18, 2, 1, 0, 0, 0, 3.85f, 0.75f, 0, 0, 0.75f, 0, 1, 0, 0, 0, 0, 0, 3.15f, 0.5f, 0, -0.5f, 0.5f, 0, 1, 0, 0, 0);
		bodyModel[110].setRotationPoint(44.0f, 4.0f, -6.0f);

		bodyModel[111] = new ModelRendererTurbo(this, 169, 89, textureX, textureY); // Box 167
		bodyModel[111].addShapeBox(0, 0, 0, 18, 2, 1, 0, 0, 0, 3.85f, 1, 0, 0, 1, 0, 1, 0, 0, -1, 0, 0, 3.85f, 0.75f, 0, 0, 0.75f, 0, 1, 0, 0, 0);
		bodyModel[111].setRotationPoint(44.0f, 2.0f, -6.0f);

		bodyModel[112] = new ModelRendererTurbo(this, 337, 81, textureX, textureY); // Box 168
		bodyModel[112].addBox(0, 0, 0, 1, 6, 8, 0f);
		bodyModel[112].setRotationPoint(62.0f, -4.0f, -4.0f);

		bodyModel[113] = new ModelRendererTurbo(this, 481, 81, textureX, textureY); // Box 171
		bodyModel[113].addShapeBox(0, 0, 0, 7, 6, 1, 0, -0.7f, 0, -1.45f, 0, 0, 0, 0, 0, 0, -1, 0, 1.2f, -0.75f, 0, -1.45f, 0, 0, 0, 0, 0, 0, -1, 0, 1.2f);
		bodyModel[113].setRotationPoint(56.0f, -4.0f, 5.0f);

		bodyModel[114] = new ModelRendererTurbo(this, 137, 81, textureX, textureY); // Box 172
		bodyModel[114].addShapeBox(0, 0, 0, 1, 6, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.2f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.2f);
		bodyModel[114].setRotationPoint(62.0f, -4.0f, 4.0f);

		bodyModel[115] = new ModelRendererTurbo(this, 137, 81, textureX, textureY); // Box 173
		bodyModel[115].addShapeBox(0, 0, 0, 1, 6, 1, 0, 0, 0, 0.2f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.2f, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[115].setRotationPoint(62.0f, -4.0f, -5.0f);

		bodyModel[116] = new ModelRendererTurbo(this, 1, 97, textureX, textureY); // Box 174
		bodyModel[116].addShapeBox(0, 0, 0, 19, 6, 1, 0, 0, 0, 3.85f, 0, 0, 0, 0, 0, 0, 0, 0, -4, 0, 0, 3.85f, 0, 0, 0, 0, 0, 0, 0, 0, -4);
		bodyModel[116].setRotationPoint(44.0f, -4.0f, -6.0f);

		bodyModel[117] = new ModelRendererTurbo(this, 409, 81, textureX, textureY); // Box 175
		bodyModel[117].addShapeBox(0, 0, 0, 1, 17, 1, 0, 0, 0, 0, 0, 0, -0.15f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.15f, 0, 0, 0, 0, 0, 0);
		bodyModel[117].setRotationPoint(43.0f, -15.0f, -10.0f);

		bodyModel[118] = new ModelRendererTurbo(this, 329, 89, textureX, textureY); // Box 177
		bodyModel[118].addShapeBox(0, 0, 0, 1, 17, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.15f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.15f, 0, 0, 0);
		bodyModel[118].setRotationPoint(43.0f, -15.0f, 9.0f);

		bodyModel[119] = new ModelRendererTurbo(this, 313, 89, textureX, textureY); // Box 179
		bodyModel[119].addShapeBox(0, 0, 0, 1, 2, 4, 0, 0, 0, 0, -1, 0, 0, 0, 0, -0.35f, 0, 0, -0.15f, 0, 0, 0, -1, 0, 0, 0, 0, -1.05f, 0, 0, -0.85f);
		bodyModel[119].setRotationPoint(44.0f, 4.0f, 6.0f);

		bodyModel[120] = new ModelRendererTurbo(this, 417, 89, textureX, textureY); // Box 180
		bodyModel[120].addShapeBox(0, 0, 0, 1, 2, 4, 0, 0, 0, 0, -1, 0, 0, 0, 0, -0.35f, 0, 0, -0.15f, 0, 0, 0, -1, 0, 0, 0, 0, -0.35f, 0, 0, -0.15f);
		bodyModel[120].setRotationPoint(44.0f, 2.0f, 6.0f);

		bodyModel[121] = new ModelRendererTurbo(this, 369, 89, textureX, textureY); // Box 181
		bodyModel[121].addShapeBox(0, 0, 0, 1, 16, 1, 0, 0, 0, 0, -0.18f, 0, 0, 0, 0, -0.35f, 0, 0, -0.15f, 0, 0, 0, -0.18f, 0, 0, 0, 0, -0.35f, 0, 0, -0.15f);
		bodyModel[121].setRotationPoint(44.0f, -14.0f, 9.0f);

		bodyModel[122] = new ModelRendererTurbo(this, 489, 89, textureX, textureY); // Box 183
		bodyModel[122].addShapeBox(0, 0, 0, 5, 10, 1, 0, -2, 0, -0.46f, -0.9f, 0, 0, -0.9f, 0, 0, -2, 0, 0.45f, -4, 0, -0.21f, 0, 0, 0, 0, 0, 0, -4, 0, 0.2f);
		bodyModel[122].setRotationPoint(58.0f, -14.0f, 5.0f);

		bodyModel[123] = new ModelRendererTurbo(this, 49, 97, textureX, textureY); // Box 184
		bodyModel[123].addShapeBox(0, 0, 0, 5, 10, 1, 0, -2, 0, 0.45f, -0.9f, 0, 0, -0.9f, 0, 0, -2, 0, -0.46f, -4, 0, 0.2f, 0, 0, 0, 0, 0, 0, -4, 0, -0.21f);
		bodyModel[123].setRotationPoint(58.0f, -14.0f, -6.0f);

		bodyModel[124] = new ModelRendererTurbo(this, 145, 97, textureX, textureY); // Box 185
		bodyModel[124].addShapeBox(0, 0, 0, 12, 18, 1, 0, 0.15f, 0, -3, 0, 0, -0.5f, 0, 0, 0, 0, 0, 2.5f, 0.15f, 0, -3, 0, 0, -0.5f, 0, 0, 0, 0, 0, 2.5f);
		bodyModel[124].setRotationPoint(45.0f, -12.0f, 6.0f);

		bodyModel[125] = new ModelRendererTurbo(this, 89, 97, textureX, textureY); // Box 186
		bodyModel[125].addShapeBox(0, 0, 0, 10, 2, 2, 0, 0, 0, -1.5f, 0.5f, 0, 0, 0, 0, 0, -1, 0, 1.5f, 0, 0, -1.5f, 0.5f, 0, 0, 0, 0, 0, -1, 0, 1.5f);
		bodyModel[125].setRotationPoint(45.0f, 4.0f, 4.0f);

		bodyModel[126] = new ModelRendererTurbo(this, 1, 57, textureX, textureY); // Box 187
		bodyModel[126].addShapeBox(0, 0, 0, 13, 10, 0, 0, 0, 0, 0, 0, 0, -3, 0, 0, 3, 0, 0, 0, 0, 0, 0, 0, 0, -2.75f, 0, 0, 2.75f, 0, 0, 0);
		bodyModel[126].setRotationPoint(44.0f, -14.0f, -9.5f);

		bodyModel[127] = new ModelRendererTurbo(this, 65, 97, textureX, textureY); // Box 188
		bodyModel[127].addShapeBox(0, 0, 0, 1, 10, 1, 0, 0, 0, 0.1f, 0, 0, -0.15f, 0, 0, 0.1f, 0, 0, -0.1f, 0, 0, 0.2f, 0, 0, 0, 0, 0, 0, 0, 0, -0.25f);
		bodyModel[127].setRotationPoint(57.0f, -14.0f, -7.0f);

		bodyModel[128] = new ModelRendererTurbo(this, 73, 97, textureX, textureY); // Box 189
		bodyModel[128].addShapeBox(0, 0, 0, 1, 10, 1, 0, 0.3f, 0, -0.2f, 0, 0, 0.1f, 0, 0, -0.15f, 0, 0, 0.1f, 0.3f, 0, -0.45f, 0, 0, -0.15f, 0, 0, 0, 0, 0, 0.2f);
		bodyModel[128].setRotationPoint(57.0f, -14.0f, 6.0f);

		bodyModel[129] = new ModelRendererTurbo(this, 209, 97, textureX, textureY); // Box 190
		bodyModel[129].addShapeBox(0, 0, 0, 12, 2, 1, 0, 0.2f, 0, -3, -0.31f, 0, -0.21f, 0, 0, 0.1f, 0, 0, 2.65f, 0.2f, 0, -3, -0.31f, 0, -0.25f, 0, 0, 0.12f, 0, 0, 2.65f);
		bodyModel[129].setRotationPoint(45.0f, -14.0f, 6.0f);

		bodyModel[130] = new ModelRendererTurbo(this, 1, 105, textureX, textureY); // Box 191
		bodyModel[130].addShapeBox(0, 0, 0, 19, 1, 1, 0, 0, 0, -4, -1, 0, 0, -1, 0, 0, 0, 0, 3.85f, 0, 0, -4, -0.9f, 0, 0, -0.9f, 0, 0, 0, 0, 3.85f);
		bodyModel[130].setRotationPoint(44.0f, -15.0f, 5.0f);

		bodyModel[131] = new ModelRendererTurbo(this, 209, 105, textureX, textureY); // Box 193
		bodyModel[131].addShapeBox(0, 0, 0, 19, 1, 1, 0, 0, 0, 3.85f, -1, 0, 0, -1, 0, 0, 0, 0, -4, 0, 0, 3.85f, -0.9f, 0, 0, -0.9f, 0, 0, 0, 0, -4);
		bodyModel[131].setRotationPoint(44.0f, -15.0f, -6.0f);

		bodyModel[132] = new ModelRendererTurbo(this, 369, 97, textureX, textureY); // Box 195
		bodyModel[132].addShapeBox(0, 0, 0, 1, 1, 10, 0, 0, 0, 0.22f, 0, 0, 0, 0, 0, 0, 0, 0, 0.22f, -0.09f, 0, 0.22f, 0.09f, 0, 0, 0.09f, 0, 0, -0.09f, 0, 0.22f);
		bodyModel[132].setRotationPoint(61.0f, -15.0f, -5.0f);

		bodyModel[133] = new ModelRendererTurbo(this, 233, 105, textureX, textureY); // Box 196
		bodyModel[133].addShapeBox(0, 0, 0, 19, 1, 20, 0, 0, 0, -0.4f, -0.2f, 0, -4.4f, -0.2f, 0, -4.4f, 0, 0, -0.4f, 0, 0, 0, 0, 0, -4, 0, 0, -4, 0, 0, 0);
		bodyModel[133].setRotationPoint(43.0f, -16.0f, -10.0f);

		bodyModel[134] = new ModelRendererTurbo(this, 393, 97, textureX, textureY); // Box 154
		bodyModel[134].addShapeBox(0, 0, 0, 0, 10, 10, 0, -1, 0, 1, 1, 0, 1, 1, 0, 0, -1, 0, 0, 0, 0, 1, 0, 0, 1, 0, 0, 0, 0, 0, 0);
		bodyModel[134].setRotationPoint(-61.5f, -14.0f, -4.5f);

		bodyModel[135] = new ModelRendererTurbo(this, 417, 97, textureX, textureY); // Box 155
		bodyModel[135].addShapeBox(0, 0, 0, 0, 10, 10, 0, 1, 0, 0, -1, 0, 0, -1, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[135].setRotationPoint(62.5f, -14.0f, -5.0f);

		bodyModel[136] = new ModelRendererTurbo(this, 361, 97, textureX, textureY); // Box 157
		bodyModel[136].addShapeBox(0, 0, 0, 3, 10, 0, 0, -1.5f, 0, -2.5f, 1, 0, -2, 1, 0, 2, -1.5f, 0, 2.5f, 0, 0, -2.75f, 1, 0, -2, 1, 0, 2, 0, 0, 2.75f);
		bodyModel[136].setRotationPoint(-61.0f, -14.0f, -8.5f);

		bodyModel[137] = new ModelRendererTurbo(this, 449, 97, textureX, textureY); // Box 158
		bodyModel[137].addShapeBox(0, 0, 0, 3, 10, 0, 0, -1, 0, 2.5f, 1, 0, 2, 1, 0, -2, -1, 0, -2.5f, 0, 0, 2.75f, 1, 0, 2, 1, 0, -2, 0, 0, -2.75f);
		bodyModel[137].setRotationPoint(-61.0f, -14.0f, 8.5f);

		bodyModel[138] = new ModelRendererTurbo(this, 457, 97, textureX, textureY); // Box 159
		bodyModel[138].addShapeBox(0, 0, 0, 3, 10, 0, 0, 1, 0, 2, -2, 0, 2.5f, -2, 0, -2.5f, 1, 0, -2, 1, 0, 2, 0, 0, 2.75f, 0, 0, -2.75f, 1, 0, -2);
		bodyModel[138].setRotationPoint(59.0f, -14.0f, 8.5f);

		bodyModel[139] = new ModelRendererTurbo(this, 465, 97, textureX, textureY); // Box 160
		bodyModel[139].addShapeBox(0, 0, 0, 3, 10, 0, 0, 1, 0, -2, -2, 0, -2.5f, -2, 0, 2.5f, 1, 0, 2, 1, 0, -2, 0, 0, -2.75f, 0, 0, 2.75f, 1, 0, 2);
		bodyModel[139].setRotationPoint(59.0f, -14.0f, -8.5f);

		bodyModel[140] = new ModelRendererTurbo(this, 385, 97, textureX, textureY); // Box 161
		bodyModel[140].addBox(0, 0, 0, 1, 4, 4, 0f);
		bodyModel[140].setRotationPoint(-60.0f, -20.0f, -2.0f);

		bodyModel[141] = new ModelRendererTurbo(this, 385, 97, textureX, textureY); // Box 162
		bodyModel[141].addBox(0, 0, 0, 1, 4, 4, 0f);
		bodyModel[141].setRotationPoint(61.0f, -20.0f, 2.0f);
		bodyModel[141].rotateAngleY = 3.1415927f;

		bodyModel[142] = new ModelRendererTurbo(this, 337, 97, textureX, textureY); // Box 163
		bodyModel[142].addBox(0, 0, 0, 1, 3, 3, 0f);
		bodyModel[142].setRotationPoint(60.0f, -14.0f, -1.5f);

		bodyModel[143] = new ModelRendererTurbo(this, 41, 25, textureX, textureY); // Box 164
		bodyModel[143].addBox(0, 0, 0, 1, 1, 1, 0f);
		bodyModel[143].setRotationPoint(60.0f, -15.0f, -0.5f);

		bodyModel[144] = new ModelRendererTurbo(this, 473, 97, textureX, textureY); // Box 165
		bodyModel[144].addBox(0, 0, 0, 1, 3, 8, 0f);
		bodyModel[144].setRotationPoint(-60.0f, -14.0f, -4.0f);

		bodyModel[145] = new ModelRendererTurbo(this, 113, 25, textureX, textureY); // Box 166
		bodyModel[145].addBox(0, 0, 0, 1, 1, 1, 0f);
		bodyModel[145].setRotationPoint(-60.0f, -15.0f, -3.0f);

		bodyModel[146] = new ModelRendererTurbo(this, 201, 33, textureX, textureY); // Box 167
		bodyModel[146].addBox(0, 0, 0, 1, 1, 1, 0f);
		bodyModel[146].setRotationPoint(-60.0f, -15.0f, 2.0f);

		bodyModel[147] = new ModelRendererTurbo(this, 145, 65, textureX, textureY); // Box 168
		bodyModel[147].addBox(0, 0, 0, 1, 2, 2, 0f);
		bodyModel[147].setRotationPoint(-62.5f, -1.0f, -4.5f);

		bodyModel[148] = new ModelRendererTurbo(this, 153, 65, textureX, textureY); // Box 169
		bodyModel[148].addBox(0, 0, 0, 1, 2, 2, 0f);
		bodyModel[148].setRotationPoint(-62.5f, -1.0f, 2.5f);

		bodyModel[149] = new ModelRendererTurbo(this, 113, 105, textureX, textureY); // Box 172
		bodyModel[149].addShapeBox(0, 0, 0, 1, 3, 14, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, -0.5f, -0.5f, 0);
		bodyModel[149].setRotationPoint(-62.5f, 6.0f, -7.0f);
		bodyModel[149].rotateAngleZ = -0.5235988f;

		bodyModel[150] = new ModelRendererTurbo(this, 449, 57, textureX, textureY); // Box 173
		bodyModel[150].addBox(0, 0, 0, 4, 1, 2, 0f);
		bodyModel[150].setRotationPoint(-62.4f, 7.0f, -1.0f);

		bodyModel[151] = new ModelRendererTurbo(this, 353, 97, textureX, textureY); // Box 175
		bodyModel[151].addShapeBox(0, 0, 0, 1, 2, 2, 0, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f);
		bodyModel[151].setRotationPoint(62.25f, -3.5f, -3.0f);

		bodyModel[152] = new ModelRendererTurbo(this, 313, 105, textureX, textureY); // Box 174
		bodyModel[152].addShapeBox(0, 0, 0, 2, 17, 8, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0, 1.5f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0, 1.5f);
		bodyModel[152].setRotationPoint(-49.0f, -15.0f, -8.0f);

		bodyModel[153] = new ModelRendererTurbo(this, 489, 105, textureX, textureY); // Box 175
		bodyModel[153].addShapeBox(0, 0, 0, 1, 21, 8, 0, 0, 0, 2, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 2, 0, 0, 0, 0, 0, 0);
		bodyModel[153].setRotationPoint(-49.0f, -15.0f, 0.0f);
		bodyModel[153].rotateAngleY = -0.27925268f;

		bodyModel[154] = new ModelRendererTurbo(this, 25, 113, textureX, textureY); // Box 177
		bodyModel[154].addShapeBox(0, 0, 0, 4, 5, 8, 0, 0, 0.75f, 0, 0, 0, 0, 0, 0, 0, 0, 0.75f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[154].setRotationPoint(-61.0f, -3.0f, -5.0f);

		bodyModel[155] = new ModelRendererTurbo(this, 417, 97, textureX, textureY); // Box 178
		bodyModel[155].addBox(0, 0, 0, 2, 2, 2, 0f);
		bodyModel[155].setRotationPoint(-54.0f, 0.0f, -2.0f);

		bodyModel[156] = new ModelRendererTurbo(this, 297, 105, textureX, textureY); // Box 179
		bodyModel[156].addBox(0, 0, 0, 4, 1, 4, 0f);
		bodyModel[156].setRotationPoint(-55.0f, -1.0f, -3.0f);

		bodyModel[157] = new ModelRendererTurbo(this, 201, 105, textureX, textureY); // Box 180
		bodyModel[157].addShapeBox(0, 0, 0, 1, 5, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0.5f, 0, 0);
		bodyModel[157].setRotationPoint(-51.5f, -6.0f, -3.0f);

		bodyModel[158] = new ModelRendererTurbo(this, 473, 97, textureX, textureY); // Box 181
		bodyModel[158].addBox(0, 0, 0, 1, 2, 2, 0f);
		bodyModel[158].setRotationPoint(-51.5f, -8.0f, -2.0f);

		bodyModel[159] = new ModelRendererTurbo(this, 9, 73, textureX, textureY); // Box 182
		bodyModel[159].addBox(0, 0, 0, 4, 1, 1, 0f);
		bodyModel[159].setRotationPoint(-55.0f, -4.0f, -4.0f);

		bodyModel[160] = new ModelRendererTurbo(this, 313, 97, textureX, textureY); // Box 183
		bodyModel[160].addBox(0, 0, 0, 4, 1, 1, 0f);
		bodyModel[160].setRotationPoint(-55.0f, -4.0f, 1.0f);

		bodyModel[161] = new ModelRendererTurbo(this, 1, 129, textureX, textureY); // Box 184
		bodyModel[161].addShapeBox(0, 0, 0, 4, 1, 5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[161].setRotationPoint(-40.0f, -1.0f, 4.0f);

		bodyModel[162] = new ModelRendererTurbo(this, 20, 130, textureX, textureY); // Box 185
		bodyModel[162].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[162].setRotationPoint(-36.5f, -5.0f, 4.0f);

		bodyModel[163] = new ModelRendererTurbo(this, 20, 130, textureX, textureY); // Box 186
		bodyModel[163].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[163].setRotationPoint(-29.5f, -5.0f, 4.0f);

		bodyModel[164] = new ModelRendererTurbo(this, 1, 129, textureX, textureY); // Box 187
		bodyModel[164].addShapeBox(0, 0, 0, 4, 1, 5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[164].setRotationPoint(-33.0f, -1.0f, 4.0f);

		bodyModel[165] = new ModelRendererTurbo(this, 1, 129, textureX, textureY); // Box 189
		bodyModel[165].addShapeBox(0, 0, 0, 4, 1, 5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[165].setRotationPoint(-40.0f, -1.0f, -9.0f);

		bodyModel[166] = new ModelRendererTurbo(this, 1, 129, textureX, textureY); // Box 193
		bodyModel[166].addShapeBox(0, 0, 0, 4, 1, 5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[166].setRotationPoint(-26.0f, -1.0f, 4.0f);

		bodyModel[167] = new ModelRendererTurbo(this, 1, 129, textureX, textureY); // Box 194
		bodyModel[167].addShapeBox(0, 0, 0, 4, 1, 5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[167].setRotationPoint(-19.0f, -1.0f, 4.0f);

		bodyModel[168] = new ModelRendererTurbo(this, 1, 129, textureX, textureY); // Box 182
		bodyModel[168].addShapeBox(0, 0, 0, 4, 1, 5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[168].setRotationPoint(-33.0f, -1.0f, -9.0f);

		bodyModel[169] = new ModelRendererTurbo(this, 1, 129, textureX, textureY); // Box 183
		bodyModel[169].addShapeBox(0, 0, 0, 4, 1, 5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[169].setRotationPoint(-26.0f, -1.0f, -9.0f);

		bodyModel[170] = new ModelRendererTurbo(this, 1, 129, textureX, textureY); // Box 184
		bodyModel[170].addShapeBox(0, 0, 0, 4, 1, 5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[170].setRotationPoint(-19.0f, -1.0f, -9.0f);

		bodyModel[171] = new ModelRendererTurbo(this, 1, 129, textureX, textureY); // Box 185
		bodyModel[171].addShapeBox(0, 0, 0, 4, 1, 5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[171].setRotationPoint(-12.0f, -1.0f, -9.0f);

		bodyModel[172] = new ModelRendererTurbo(this, 1, 129, textureX, textureY); // Box 186
		bodyModel[172].addShapeBox(0, 0, 0, 4, 1, 5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[172].setRotationPoint(-5.0f, -1.0f, -9.0f);

		bodyModel[173] = new ModelRendererTurbo(this, 1, 129, textureX, textureY); // Box 187
		bodyModel[173].addShapeBox(0, 0, 0, 4, 1, 5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[173].setRotationPoint(2.0f, -1.0f, -9.0f);

		bodyModel[174] = new ModelRendererTurbo(this, 1, 129, textureX, textureY); // Box 188
		bodyModel[174].addShapeBox(0, 0, 0, 4, 1, 5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[174].setRotationPoint(9.0f, -1.0f, -9.0f);

		bodyModel[175] = new ModelRendererTurbo(this, 1, 129, textureX, textureY); // Box 189
		bodyModel[175].addShapeBox(0, 0, 0, 4, 1, 5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[175].setRotationPoint(16.0f, -1.0f, -9.0f);

		bodyModel[176] = new ModelRendererTurbo(this, 1, 129, textureX, textureY); // Box 190
		bodyModel[176].addShapeBox(0, 0, 0, 4, 1, 5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[176].setRotationPoint(23.0f, -1.0f, -9.0f);

		bodyModel[177] = new ModelRendererTurbo(this, 1, 129, textureX, textureY); // Box 191
		bodyModel[177].addShapeBox(0, 0, 0, 4, 1, 5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[177].setRotationPoint(30.0f, -1.0f, -9.0f);

		bodyModel[178] = new ModelRendererTurbo(this, 1, 129, textureX, textureY); // Box 192
		bodyModel[178].addShapeBox(0, 0, 0, 4, 1, 5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[178].setRotationPoint(37.0f, -1.0f, -9.0f);

		bodyModel[179] = new ModelRendererTurbo(this, 1, 129, textureX, textureY); // Box 193
		bodyModel[179].addShapeBox(0, 0, 0, 4, 1, 5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[179].setRotationPoint(37.0f, -1.0f, 4.0f);

		bodyModel[180] = new ModelRendererTurbo(this, 1, 129, textureX, textureY); // Box 194
		bodyModel[180].addShapeBox(0, 0, 0, 4, 1, 5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[180].setRotationPoint(30.0f, -1.0f, 4.0f);

		bodyModel[181] = new ModelRendererTurbo(this, 1, 129, textureX, textureY); // Box 195
		bodyModel[181].addShapeBox(0, 0, 0, 4, 1, 5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[181].setRotationPoint(23.0f, -1.0f, 4.0f);

		bodyModel[182] = new ModelRendererTurbo(this, 1, 129, textureX, textureY); // Box 196
		bodyModel[182].addShapeBox(0, 0, 0, 4, 1, 5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[182].setRotationPoint(16.0f, -1.0f, 4.0f);

		bodyModel[183] = new ModelRendererTurbo(this, 20, 130, textureX, textureY); // Box 197
		bodyModel[183].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[183].setRotationPoint(-22.5f, -5.0f, 4.0f);

		bodyModel[184] = new ModelRendererTurbo(this, 20, 130, textureX, textureY); // Box 198
		bodyModel[184].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[184].setRotationPoint(-15.5f, -5.0f, 4.0f);

		bodyModel[185] = new ModelRendererTurbo(this, 20, 130, textureX, textureY); // Box 199
		bodyModel[185].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[185].setRotationPoint(40.5f, -5.0f, 4.0f);

		bodyModel[186] = new ModelRendererTurbo(this, 20, 130, textureX, textureY); // Box 200
		bodyModel[186].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[186].setRotationPoint(-8.5f, -5.0f, -9.0f);

		bodyModel[187] = new ModelRendererTurbo(this, 20, 130, textureX, textureY); // Box 201
		bodyModel[187].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[187].setRotationPoint(-15.5f, -5.0f, -9.0f);

		bodyModel[188] = new ModelRendererTurbo(this, 20, 130, textureX, textureY); // Box 202
		bodyModel[188].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[188].setRotationPoint(-22.5f, -5.0f, -9.0f);

		bodyModel[189] = new ModelRendererTurbo(this, 20, 130, textureX, textureY); // Box 203
		bodyModel[189].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[189].setRotationPoint(-29.5f, -5.0f, -9.0f);

		bodyModel[190] = new ModelRendererTurbo(this, 20, 130, textureX, textureY); // Box 204
		bodyModel[190].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[190].setRotationPoint(-36.5f, -5.0f, -9.0f);

		bodyModel[191] = new ModelRendererTurbo(this, 20, 130, textureX, textureY); // Box 205
		bodyModel[191].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[191].setRotationPoint(-1.5f, -5.0f, -9.0f);

		bodyModel[192] = new ModelRendererTurbo(this, 20, 130, textureX, textureY); // Box 206
		bodyModel[192].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[192].setRotationPoint(33.5f, -5.0f, -9.0f);

		bodyModel[193] = new ModelRendererTurbo(this, 20, 130, textureX, textureY); // Box 207
		bodyModel[193].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[193].setRotationPoint(40.5f, -5.0f, -9.0f);

		bodyModel[194] = new ModelRendererTurbo(this, 20, 130, textureX, textureY); // Box 208
		bodyModel[194].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[194].setRotationPoint(33.5f, -5.0f, 4.0f);

		bodyModel[195] = new ModelRendererTurbo(this, 20, 130, textureX, textureY); // Box 209
		bodyModel[195].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[195].setRotationPoint(26.5f, -5.0f, 4.0f);

		bodyModel[196] = new ModelRendererTurbo(this, 20, 130, textureX, textureY); // Box 210
		bodyModel[196].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[196].setRotationPoint(19.5f, -5.0f, 4.0f);

		bodyModel[197] = new ModelRendererTurbo(this, 20, 130, textureX, textureY); // Box 211
		bodyModel[197].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[197].setRotationPoint(26.5f, -5.0f, -9.0f);

		bodyModel[198] = new ModelRendererTurbo(this, 20, 130, textureX, textureY); // Box 212
		bodyModel[198].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[198].setRotationPoint(5.5f, -5.0f, -9.0f);

		bodyModel[199] = new ModelRendererTurbo(this, 20, 130, textureX, textureY); // Box 213
		bodyModel[199].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[199].setRotationPoint(12.5f, -5.0f, -9.0f);

		bodyModel[200] = new ModelRendererTurbo(this, 20, 130, textureX, textureY); // Box 214
		bodyModel[200].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[200].setRotationPoint(19.5f, -5.0f, -9.0f);

		bodyModel[201] = new ModelRendererTurbo(this, 121, 17, textureX, textureY); // Box 216
		bodyModel[201].addShapeBox(0, 0, 0, 2, 1, 1, 0, 0, -1.5f, 0, 0, -1.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 1, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[201].setRotationPoint(-30.5f, -30.0f, -9.0f);

		bodyModel[202] = new ModelRendererTurbo(this, 300, 35, textureX, textureY); // Box 0
		bodyModel[202].addShapeBox(0, 0, 0, 2, 3, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, -2, 0, 0, -2, 1, 0, -1, -1, 0, -1, -1, 0, -1, 1, 0, -1);
		bodyModel[202].setRotationPoint(-39.0f, 4.0f, -10.0f);

		bodyModel[203] = new ModelRendererTurbo(this, 300, 35, textureX, textureY); // Box 1
		bodyModel[203].addShapeBox(0, 0, 0, 2, 3, 2, 0, 0, 0, -2, 0, 0, -2, 0, 0, 0, 0, 0, 0, 1, 0, -1, -1, 0, -1, -1, 0, -1, 1, 0, -1);
		bodyModel[203].setRotationPoint(-39.0f, 4.0f, 8.0f);

		bodyModel[204] = new ModelRendererTurbo(this, 300, 35, textureX, textureY); // Box 2
		bodyModel[204].addShapeBox(0, 0, 0, 2, 3, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, -2, 0, 0, -2, 1, 0, -0.5f, -1, 0, -0.5f, -1, 0, -1.5f, 1, 0, -1.5f);
		bodyModel[204].setRotationPoint(20.0f, 4.0f, -10.0f);

		bodyModel[205] = new ModelRendererTurbo(this, 300, 35, textureX, textureY); // Box 3
		bodyModel[205].addShapeBox(0, 0, 0, 2, 3, 2, 0, 0, 0, -2, 0, 0, -2, 0, 0, 0, 0, 0, 0, 1, 0, -1.5f, -1, 0, -1.5f, -1, 0, -0.5f, 1, 0, -0.5f);
		bodyModel[205].setRotationPoint(20.0f, 4.0f, 8.0f);

		bodyModel[206] = new ModelRendererTurbo(this, 300, 35, textureX, textureY); // Box 4
		bodyModel[206].addShapeBox(0, 0, 0, 2, 3, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, -2, 0, 0, -2, -1, 0, -0.5f, 1, 0, -0.5f, 1, 0, -1.5f, -1, 0, -1.5f);
		bodyModel[206].setRotationPoint(-21.0f, 4.0f, -10.0f);

		bodyModel[207] = new ModelRendererTurbo(this, 300, 35, textureX, textureY); // Box 5
		bodyModel[207].addShapeBox(0, 0, 0, 2, 3, 2, 0, 0, 0, -2, 0, 0, -2, 0, 0, 0, 0, 0, 0, -1, 0, -1.5f, 1, 0, -1.5f, 1, 0, -0.5f, -1, 0, -0.5f);
		bodyModel[207].setRotationPoint(-21.0f, 4.0f, 8.0f);

		bodyModel[208] = new ModelRendererTurbo(this, 300, 35, textureX, textureY); // Box 6
		bodyModel[208].addShapeBox(0, 0, 0, 2, 3, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, -2, 0, 0, -2, -1, 0, -1, 1, 0, -1, 1, 0, -1, -1, 0, -1);
		bodyModel[208].setRotationPoint(38.0f, 4.0f, -10.0f);

		bodyModel[209] = new ModelRendererTurbo(this, 300, 35, textureX, textureY); // Box 7
		bodyModel[209].addShapeBox(0, 0, 0, 2, 3, 2, 0, 0, 0, -2, 0, 0, -2, 0, 0, 0, 0, 0, 0, -1, 0, -1, 1, 0, -1, 1, 0, -1, -1, 0, -1);
		bodyModel[209].setRotationPoint(38.0f, 4.0f, 8.0f);

		bodyModel[210] = new ModelRendererTurbo(this, 40, 130, textureX, textureY); // Box 20
		bodyModel[210].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0.05f, 0, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f);
		bodyModel[210].setRotationPoint(-36.4f, -6.0f, 4.0f);

		bodyModel[211] = new ModelRendererTurbo(this, 40, 130, textureX, textureY); // Box 21
		bodyModel[211].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0.05f, 0, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f);
		bodyModel[211].setRotationPoint(-36.4f, -6.0f, -9.0f);

		bodyModel[212] = new ModelRendererTurbo(this, 40, 130, textureX, textureY); // Box 22
		bodyModel[212].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0.05f, 0, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f);
		bodyModel[212].setRotationPoint(-29.4f, -6.0f, 4.0f);

		bodyModel[213] = new ModelRendererTurbo(this, 40, 130, textureX, textureY); // Box 23
		bodyModel[213].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0.05f, 0, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f);
		bodyModel[213].setRotationPoint(-29.4f, -6.0f, -9.0f);

		bodyModel[214] = new ModelRendererTurbo(this, 40, 130, textureX, textureY); // Box 24
		bodyModel[214].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0.05f, 0, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f);
		bodyModel[214].setRotationPoint(-22.4f, -6.0f, 4.0f);

		bodyModel[215] = new ModelRendererTurbo(this, 40, 130, textureX, textureY); // Box 25
		bodyModel[215].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0.05f, 0, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f);
		bodyModel[215].setRotationPoint(-22.4f, -6.0f, -9.0f);

		bodyModel[216] = new ModelRendererTurbo(this, 40, 130, textureX, textureY); // Box 26
		bodyModel[216].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0.05f, 0, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f);
		bodyModel[216].setRotationPoint(-15.4f, -6.0f, 4.0f);

		bodyModel[217] = new ModelRendererTurbo(this, 40, 130, textureX, textureY); // Box 27
		bodyModel[217].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0.05f, 0, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f);
		bodyModel[217].setRotationPoint(-15.4f, -6.0f, -9.0f);

		bodyModel[218] = new ModelRendererTurbo(this, 40, 130, textureX, textureY); // Box 28
		bodyModel[218].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0.05f, 0, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f);
		bodyModel[218].setRotationPoint(-8.4f, -6.0f, -9.0f);

		bodyModel[219] = new ModelRendererTurbo(this, 40, 130, textureX, textureY); // Box 29
		bodyModel[219].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0.05f, 0, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f);
		bodyModel[219].setRotationPoint(19.6f, -6.0f, 4.0f);

		bodyModel[220] = new ModelRendererTurbo(this, 40, 130, textureX, textureY); // Box 30
		bodyModel[220].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0.05f, 0, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f);
		bodyModel[220].setRotationPoint(19.6f, -6.0f, -9.0f);

		bodyModel[221] = new ModelRendererTurbo(this, 40, 130, textureX, textureY); // Box 31
		bodyModel[221].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0.05f, 0, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f);
		bodyModel[221].setRotationPoint(26.6f, -6.0f, 4.0f);

		bodyModel[222] = new ModelRendererTurbo(this, 40, 130, textureX, textureY); // Box 32
		bodyModel[222].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0.05f, 0, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f);
		bodyModel[222].setRotationPoint(26.6f, -6.0f, -9.0f);

		bodyModel[223] = new ModelRendererTurbo(this, 40, 130, textureX, textureY); // Box 33
		bodyModel[223].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0.05f, 0, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f);
		bodyModel[223].setRotationPoint(33.6f, -6.0f, 4.0f);

		bodyModel[224] = new ModelRendererTurbo(this, 40, 130, textureX, textureY); // Box 34
		bodyModel[224].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0.05f, 0, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f);
		bodyModel[224].setRotationPoint(33.6f, -6.0f, -9.0f);

		bodyModel[225] = new ModelRendererTurbo(this, 40, 130, textureX, textureY); // Box 35
		bodyModel[225].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0.05f, 0, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f);
		bodyModel[225].setRotationPoint(40.6f, -6.0f, 4.0f);

		bodyModel[226] = new ModelRendererTurbo(this, 40, 130, textureX, textureY); // Box 36
		bodyModel[226].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0.05f, 0, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f);
		bodyModel[226].setRotationPoint(40.6f, -6.0f, -9.0f);

		bodyModel[227] = new ModelRendererTurbo(this, 40, 130, textureX, textureY); // Box 37
		bodyModel[227].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0.05f, 0, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f);
		bodyModel[227].setRotationPoint(12.6f, -6.0f, -9.0f);

		bodyModel[228] = new ModelRendererTurbo(this, 40, 130, textureX, textureY); // Box 38
		bodyModel[228].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0.05f, 0, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f);
		bodyModel[228].setRotationPoint(5.6f, -6.0f, -9.0f);

		bodyModel[229] = new ModelRendererTurbo(this, 40, 130, textureX, textureY); // Box 242
		bodyModel[229].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0.05f, 0, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f, -0.5f, 0, 0.05f, -0.5f, 0, 0.05f, 0, 0, 0.05f);
		bodyModel[229].setRotationPoint(-1.4f, -6.0f, -9.0f);

		bodyModel[230] = new ModelRendererTurbo(this, 95, 59, textureX, textureY); // Box 243
		bodyModel[230].addShapeBox(0, 0, 0, 16, 1, 12, 0, -0.4f, 0, -0.4f, -0.4f, 0, -0.4f, -0.4f, 0, -0.4f, -0.4f, 0, -0.4f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[230].setRotationPoint(-12.0f, -17.0f, -6.0f);

		bodyModel[231] = new ModelRendererTurbo(this, 95, 59, textureX, textureY); // Box 244
		bodyModel[231].addShapeBox(0, 0, 0, 16, 1, 12, 0, -0.4f, 0, -0.4f, -0.4f, 0, -0.4f, -0.4f, 0, -0.4f, -0.4f, 0, -0.4f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[231].setRotationPoint(11.0f, -17.0f, -6.0f);

		bodyModel[232] = new ModelRendererTurbo(this, 95, 59, textureX, textureY); // Box 0
		bodyModel[232].addShapeBox(0, 0, 0, 16, 1, 12, 0, -0.4f, 0, -0.4f, -0.4f, 0, -0.4f, -0.4f, 0, -0.4f, -0.4f, 0, -0.4f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[232].setRotationPoint(34.0f, -17.0f, -6.0f);

		bodyModel[233] = new ModelRendererTurbo(this, 353, 97, textureX, textureY); // Box 0
		bodyModel[233].addShapeBox(0, 0, 0, 1, 2, 2, 0, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f);
		bodyModel[233].setRotationPoint(62.25f, -3.5f, 1.0f);

		bodyModel[234] = new ModelRendererTurbo(this, 145, 75, textureX, textureY); // Box 1
		bodyModel[234].addBox(0, 0, 0, 1, 2, 1, 0f);
		bodyModel[234].setRotationPoint(-62.25f, -1.0f, 4.5f);

		bodyModel[235] = new ModelRendererTurbo(this, 145, 75, textureX, textureY); // Box 2
		bodyModel[235].addBox(0, 0, 0, 1, 2, 1, 0f);
		bodyModel[235].setRotationPoint(-62.25f, -1.0f, -5.5f);

		bodyModel[236] = new ModelRendererTurbo(this, 41, 33, textureX, textureY); // Box 249
		bodyModel[236].addShapeBox(0, 0, 0, 1, 6, 1, 0, -5, 0, -3.5f, 5, 0, -3.5f, 5, 0, 3.5f, -5, 0, 3.5f, -0.25f, 0, 0.5f, -0.25f, 0, 0.5f, -0.25f, 0, -0.75f, -0.25f, 0, -0.75f);
		bodyModel[236].setRotationPoint(-34.75f, -29.0f, 0.5f);

		bodyModel[237] = new ModelRendererTurbo(this, 41, 33, textureX, textureY); // Box 250
		bodyModel[237].addShapeBox(0, 0, 0, 1, 6, 1, 0, 5, 0, 3.5f, -5, 0, 3.5f, -5, 0, -3.5f, 5, 0, -3.5f, -0.25f, 0, -0.75f, -0.25f, 0, -0.75f, -0.25f, 0, 0.5f, -0.25f, 0, 0.5f);
		bodyModel[237].setRotationPoint(-24.75f, -29.0f, -1.5f);

		bodyModel[238] = new ModelRendererTurbo(this, 41, 33, textureX, textureY); // Box 251
		bodyModel[238].addShapeBox(0, 0, 0, 1, 6, 1, 0, 5, 0, -3.5f, -5, 0, -3.5f, -5, 0, 3.5f, 5, 0, 3.5f, -0.25f, 0, 0.5f, -0.25f, 0, 0.5f, -0.25f, 0, -0.75f, -0.25f, 0, -0.75f);
		bodyModel[238].setRotationPoint(-24.75f, -29.0f, 0.5f);

		bodyModel[239] = new ModelRendererTurbo(this, 89, 57, textureX, textureY); // Box 252
		bodyModel[239].addShapeBox(0, 0, 0, 1, 6, 2, 0, 0, 0, -0.25f, -0.5f, 0, -0.25f, -0.5f, 0, -0.25f, 0, 0, -0.25f, 5, 0, -0.25f, -5.5f, 0, -0.25f, -5.5f, 0, -0.25f, 5, 0, -0.25f);
		bodyModel[239].setRotationPoint(-24.5f, -23.0f, -1.0f);

		flipAll();
	}

	// ===== WOZKI (Model105Na_Bogie) =====
	// czopy w modelu pudla: x=-29 i x=30, srodek wozka x=0, 16 jednostek = 1 blok
	private static final float BOGIE_FRONT_X = 1.875F;   // wozek pod x=30
	private static final float BOGIE_REAR_X  = -1.8125F; // wozek pod x=-29
	private static final float BOGIE_Y       = 0F;       // wysokosc wozkow (minus = wyzej, 0.0625 = 1 mikroblok)

	private final Model105Na_Bogie bogie = new Model105Na_Bogie();

	@Override
	public void render(net.minecraft.entity.Entity entity, float f0, float f1, float f2, float f3, float f4, float scale) {
		super.render(entity, f0, f1, f2, f3, f4, scale); // pudlo

		tmt.Tessellator.bindTexture(new net.minecraft.util.ResourceLocation(trainaddon.common.library.Info.modID,
				"textures/trains/Locomotives/Electric/105Na_/105Na_Bogie.png"));

		org.lwjgl.opengl.GL11.glPushMatrix();
		org.lwjgl.opengl.GL11.glTranslatef(BOGIE_FRONT_X, BOGIE_Y, 0F);
		bogie.render(entity, f0, f1, f2, f3, f4, scale);
		org.lwjgl.opengl.GL11.glPopMatrix();

		org.lwjgl.opengl.GL11.glPushMatrix();
		org.lwjgl.opengl.GL11.glTranslatef(BOGIE_REAR_X, BOGIE_Y, 0F);
		bogie.render(entity, f0, f1, f2, f3, f4, scale);
		org.lwjgl.opengl.GL11.glPopMatrix();
	}

}