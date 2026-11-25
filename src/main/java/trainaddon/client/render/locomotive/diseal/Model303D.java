//FMT-Marker DFM-1.0
//Creator: IceWelder
//Creator: GREEN PC

package trainaddon.client.render.locomotive.diseal;

import tmt.ModelConverter;
import tmt.ModelRendererTurbo;

/** This file was exported via the (Default) FlansMod Exporter of<br>
 *  FMT (Fex's Modelling Toolbox) v.2.7.7 &copy; 2026 - Fexcraft.net<br>
 *  All rights reserved. For this Model's License contact the Author/Creator.
 */
public class Model303D extends ModelConverter {

	private int textureX = 512;
	private int textureY = 256; // tekstura 303D ma 512x256

	public Model303D(){
		bodyModel = new ModelRendererTurbo[234];
		//
		bodyModel[0] = new ModelRendererTurbo(this, 0, 46, textureX, textureY); // Box 1
		bodyModel[0].addBox(0, 0, 0, 113, 10, 22, 0f);
		bodyModel[0].setRotationPoint(-53.0f, -10.0f, -11.0f);

		bodyModel[1] = new ModelRendererTurbo(this, 411, 62, textureX, textureY); // Box 1
		bodyModel[1].addBox(0, 0, 0, 13, 2, 22, 0f);
		bodyModel[1].setRotationPoint(60.0f, -2.0f, -11.0f);

		bodyModel[2] = new ModelRendererTurbo(this, 441, 87, textureX, textureY); // Box 1
		bodyModel[2].addBox(0, 0, 0, 4, 3, 22, 0f);
		bodyModel[2].setRotationPoint(69.0f, 0.0f, -11.0f);

		bodyModel[3] = new ModelRendererTurbo(this, 245, 108, textureX, textureY); // Box 1
		bodyModel[3].addShapeBox(0, 0, 0, 3, 3, 22, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -3, 0, 0, 0, 0, 0, 0, 0, 0, -3, 0);
		bodyModel[3].setRotationPoint(66.0f, 0.0f, -11.0f);

		bodyModel[4] = new ModelRendererTurbo(this, 271, 62, textureX, textureY); // Box 46
		bodyModel[4].addBox(0, 0, 0, 33, 7, 12, 0f);
		bodyModel[4].setRotationPoint(-12.5f, 0.0f, -6.0f);

		bodyModel[5] = new ModelRendererTurbo(this, 428, 62, textureX, textureY); // Box 47
		bodyModel[5].addShapeBox(0, 0, 0, 1, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[5].setRotationPoint(14.0f, 0.0f, -11.0f);

		bodyModel[6] = new ModelRendererTurbo(this, 280, 62, textureX, textureY); // Box 47
		bodyModel[6].addShapeBox(0, 0, 0, 1, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[6].setRotationPoint(18.0f, 0.0f, -11.0f);

		bodyModel[7] = new ModelRendererTurbo(this, 270, 62, textureX, textureY); // Box 47
		bodyModel[7].addShapeBox(0, 0, 0, 1, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[7].setRotationPoint(14.0f, 0.0f, 11.0f);

		bodyModel[8] = new ModelRendererTurbo(this, 281, 37, textureX, textureY); // Box 47
		bodyModel[8].addShapeBox(0, 0, 0, 1, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[8].setRotationPoint(18.0f, 0.0f, 11.0f);

		bodyModel[9] = new ModelRendererTurbo(this, 353, 87, textureX, textureY); // Box 61
		bodyModel[9].addBox(0, 0, 0, 23, 5, 5, 0f);
		bodyModel[9].setRotationPoint(-12.5f, 0.0f, 6.0f);

		bodyModel[10] = new ModelRendererTurbo(this, 338, 8, textureX, textureY); // Box 61
		bodyModel[10].addBox(0, 0, 0, 23, 5, 5, 0f);
		bodyModel[10].setRotationPoint(-12.5f, 0.0f, -11.0f);

		bodyModel[11] = new ModelRendererTurbo(this, 340, 62, textureX, textureY); // Box 1
		bodyModel[11].addBox(0, 0, 0, 13, 2, 22, 0f);
		bodyModel[11].setRotationPoint(-66.0f, -2.0f, -11.0f);

		bodyModel[12] = new ModelRendererTurbo(this, 388, 87, textureX, textureY); // Box 1
		bodyModel[12].addBox(0, 0, 0, 4, 3, 22, 0f);
		bodyModel[12].setRotationPoint(-66.0f, 0.0f, -11.0f);

		bodyModel[13] = new ModelRendererTurbo(this, 353, 98, textureX, textureY); // Box 1
		bodyModel[13].addShapeBox(0, 0, 0, 3, 3, 22, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -3, 0, 0, -3, 0, 0, 0, 0);
		bodyModel[13].setRotationPoint(-62.0f, 0.0f, -11.0f);

		bodyModel[14] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Box 66
		bodyModel[14].addShapeBox(0, 0, 0, 131, 2, 22, 0, 0, 0, -2, 0, 0, -2, 0, 0, -2, 0, 0, -2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[14].setRotationPoint(-62.0f, -22.0f, -11.0f);

		bodyModel[15] = new ModelRendererTurbo(this, 0, 25, textureX, textureY); // Box 67
		bodyModel[15].addShapeBox(0, 0, 0, 131, 2, 18, 0, 0, 0, -5, 0, 0, -5, 0, 0, -5, 0, 0, -5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[15].setRotationPoint(-62.0f, -24.0f, -9.0f);

		bodyModel[16] = new ModelRendererTurbo(this, 326, 130, textureX, textureY); // Box 69
		bodyModel[16].addShapeBox(0, 0, 0, 6, 15, 1, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[16].setRotationPoint(-62.5f, -20.0f, -11.0f);

		bodyModel[17] = new ModelRendererTurbo(this, 189, 127, textureX, textureY); // Box 70
		bodyModel[17].addShapeBox(0, 0, 0, 1, 8, 12, 0, -1.5f, 0, -1, 1.5f, 0, -1, -0.5f, 0, 0, 0.5f, 0, 0, -3, 0, -1, 3, 0, -1, 1, 0, 0, -1, 0, 0);
		bodyModel[17].setRotationPoint(70.0f, -20.0f, -1.0f);

		bodyModel[18] = new ModelRendererTurbo(this, 162, 127, textureX, textureY); // Box 70
		bodyModel[18].addShapeBox(0, 0, 0, 1, 8, 12, 0, 0.5f, 0, 0, -0.5f, 0, 0, 1.5f, 0, -1, -1.5f, 0, -1, -1, 0, 0, 1, 0, 0, 3, 0, -1, -3, 0, -1);
		bodyModel[18].setRotationPoint(70.0f, -20.0f, -11.0f);

		bodyModel[19] = new ModelRendererTurbo(this, 135, 127, textureX, textureY); // Box 70
		bodyModel[19].addShapeBox(0, 0, 0, 1, 10, 12, 0, -3, 0, -1, 3, 0, -1, 1, 0, 0, -1, 0, 0, -1.5f, 0, -1, 1.5f, 0, -1, -0.5f, 0, 0, 0.5f, 0, 0);
		bodyModel[19].setRotationPoint(70.0f, -12.0f, -1.0f);

		bodyModel[20] = new ModelRendererTurbo(this, 108, 127, textureX, textureY); // Box 70
		bodyModel[20].addShapeBox(0, 0, 0, 1, 10, 12, 0, -1, 0, 0, 1, 0, 0, 3, 0, -1, -3, 0, -1, 0.5f, 0, 0, -0.5f, 0, 0, 1.5f, 0, -1, -1.5f, 0, -1);
		bodyModel[20].setRotationPoint(70.0f, -12.0f, -11.0f);

		bodyModel[21] = new ModelRendererTurbo(this, 81, 127, textureX, textureY); // Box 70
		bodyModel[21].addShapeBox(0, 0, 0, 1, 8, 12, 0, 1.5f, 0, -1, -1.5f, 0, -1, 0.5f, 0, 0, -0.5f, 0, 0, 3, 0, -1, -3, 0, -1, -1, 0, 0, 1, 0, 0);
		bodyModel[21].setRotationPoint(-64.0f, -20.0f, -1.0f);

		bodyModel[22] = new ModelRendererTurbo(this, 54, 127, textureX, textureY); // Box 70
		bodyModel[22].addShapeBox(0, 0, 0, 1, 8, 12, 0, -0.5f, 0, 0, 0.5f, 0, 0, -1.5f, 0, -1, 1.5f, 0, -1, 1, 0, 0, -1, 0, 0, -3, 0, -1, 3, 0, -1);
		bodyModel[22].setRotationPoint(-64.0f, -20.0f, -11.0f);

		bodyModel[23] = new ModelRendererTurbo(this, 27, 127, textureX, textureY); // Box 70
		bodyModel[23].addShapeBox(0, 0, 0, 1, 10, 12, 0, 3, 0, -1, -3, 0, -1, -1, 0, 0, 1, 0, 0, 1.5f, 0, -1, -1.5f, 0, -1, 0.5f, 0, 0, -0.5f, 0, 0);
		bodyModel[23].setRotationPoint(-64.0f, -12.0f, -1.0f);

		bodyModel[24] = new ModelRendererTurbo(this, 0, 127, textureX, textureY); // Box 70
		bodyModel[24].addShapeBox(0, 0, 0, 1, 10, 12, 0, 1, 0, 0, -1, 0, 0, -3, 0, -1, 3, 0, -1, -0.5f, 0, 0, 0.5f, 0, 0, -1.5f, 0, -1, 1.5f, 0, -1);
		bodyModel[24].setRotationPoint(-64.0f, -12.0f, -11.0f);

		bodyModel[25] = new ModelRendererTurbo(this, 0, 110, textureX, textureY); // Box 69
		bodyModel[25].addShapeBox(0, 0, 0, 2, 8, 1, 0, -1.75f, 0, 0, 0, 0, 0, 0, 0, 0, -2, 0, 0, -0.25f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0);
		bodyModel[25].setRotationPoint(-64.5f, -20.0f, 10.0f);

		bodyModel[26] = new ModelRendererTurbo(this, 379, 124, textureX, textureY); // Box 69
		bodyModel[26].addShapeBox(0, 0, 0, 2, 10, 1, 0, -0.25f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -1.75f, 0, 0, 0, 0, 0, 0, 0, 0, -2, 0, 0);
		bodyModel[26].setRotationPoint(-64.5f, -12.0f, 10.0f);

		bodyModel[27] = new ModelRendererTurbo(this, 274, 108, textureX, textureY); // Box 69
		bodyModel[27].addShapeBox(0, 0, 0, 2, 8, 1, 0, -2, 0, 0, 0, 0, 0, 0, 0, 0, -1.75f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.25f, 0, 0);
		bodyModel[27].setRotationPoint(-64.5f, -20.0f, -11.0f);

		bodyModel[28] = new ModelRendererTurbo(this, 312, 113, textureX, textureY); // Box 69
		bodyModel[28].addShapeBox(0, 0, 0, 2, 10, 1, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.25f, 0, 0, -2, 0, 0, 0, 0, 0, 0, 0, 0, -1.75f, 0, 0);
		bodyModel[28].setRotationPoint(-64.5f, -12.0f, -11.0f);

		bodyModel[29] = new ModelRendererTurbo(this, 310, 87, textureX, textureY); // Box 108
		bodyModel[29].addShapeBox(0, 0, 0, 10, 3, 22, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[29].setRotationPoint(-62.5f, -5.0f, -11.0f);

		bodyModel[30] = new ModelRendererTurbo(this, 400, 130, textureX, textureY); // Back Left Door
		bodyModel[30].addBox(-4, 0, -1, 4, 15, 1, 0f);
		bodyModel[30].setRotationPoint(-53.0f, -20.0f, 11.0f);

		bodyModel[31] = new ModelRendererTurbo(this, 311, 130, textureX, textureY); // Box 69
		bodyModel[31].addShapeBox(0, 0, 0, 6, 15, 1, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[31].setRotationPoint(-62.5f, -20.0f, 10.0f);

		bodyModel[32] = new ModelRendererTurbo(this, 341, 130, textureX, textureY); // Back Right Door
		bodyModel[32].addBox(-4, 0, 0, 4, 15, 1, 0f);
		bodyModel[32].setRotationPoint(-53.0f, -20.0f, -11.0f);

		bodyModel[33] = new ModelRendererTurbo(this, 231, 129, textureX, textureY); // Front Right Door
		bodyModel[33].addBox(0, 0, -1, 4, 15, 1, 0f);
		bodyModel[33].setRotationPoint(60.0f, -20.0f, 11.0f);

		bodyModel[34] = new ModelRendererTurbo(this, 498, 123, textureX, textureY); // Front Left Door
		bodyModel[34].addBox(0, 0, 0, 4, 15, 1, 0f);
		bodyModel[34].setRotationPoint(60.0f, -20.0f, -11.0f);

		bodyModel[35] = new ModelRendererTurbo(this, 267, 82, textureX, textureY); // Box 108
		bodyModel[35].addShapeBox(0, 0, 0, 10, 3, 22, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[35].setRotationPoint(60.0f, -5.0f, -11.0f);

		bodyModel[36] = new ModelRendererTurbo(this, 401, 98, textureX, textureY); // Box 69
		bodyModel[36].addShapeBox(0, 0, 0, 2, 8, 1, 0, 0, 0, 0, -1.75f, 0, 0, -2, 0, 0, 0, 0, 0, 0, 0, 0, -0.25f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[36].setRotationPoint(69.5f, -20.0f, 10.0f);

		bodyModel[37] = new ModelRendererTurbo(this, 305, 113, textureX, textureY); // Box 69
		bodyModel[37].addShapeBox(0, 0, 0, 2, 10, 1, 0, 0, 0, 0, -0.25f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -1.75f, 0, 0, -2, 0, 0, 0, 0, 0);
		bodyModel[37].setRotationPoint(69.5f, -12.0f, 10.0f);

		bodyModel[38] = new ModelRendererTurbo(this, 472, 88, textureX, textureY); // Box 69
		bodyModel[38].addShapeBox(0, 0, 0, 2, 8, 1, 0, 0, 0, 0, -2, 0, 0, -1.75f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.25f, 0, 0, 0, 0, 0);
		bodyModel[38].setRotationPoint(69.5f, -20.0f, -11.0f);

		bodyModel[39] = new ModelRendererTurbo(this, 503, 103, textureX, textureY); // Box 69
		bodyModel[39].addShapeBox(0, 0, 0, 2, 10, 1, 0, 0, 0, 0, -0.5f, 0, 0, -0.25f, 0, 0, 0, 0, 0, 0, 0, 0, -2, 0, 0, -1.75f, 0, 0, 0, 0, 0);
		bodyModel[39].setRotationPoint(69.5f, -12.0f, -11.0f);

		bodyModel[40] = new ModelRendererTurbo(this, 296, 130, textureX, textureY); // Box 69
		bodyModel[40].addShapeBox(0, 0, 0, 6, 15, 1, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[40].setRotationPoint(64.0f, -20.0f, -11.0f);

		bodyModel[41] = new ModelRendererTurbo(this, 216, 127, textureX, textureY); // Box 69
		bodyModel[41].addShapeBox(0, 0, 0, 6, 15, 1, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[41].setRotationPoint(64.0f, -20.0f, 10.0f);

		bodyModel[42] = new ModelRendererTurbo(this, 425, 0, textureX, textureY); // Box 102
		bodyModel[42].addShapeBox(0, 0, 0, 20, 3, 17, 0, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, 1, 0, 0, 1, 0, 0, 1, 0, 0, 1);
		bodyModel[42].setRotationPoint(-37.0f, -24.0f, -8.5f);

		bodyModel[43] = new ModelRendererTurbo(this, 285, 8, textureX, textureY); // Box 104
		bodyModel[43].addShapeBox(0, 0, 0, 20, 1, 12, 0, 0, 0, -2, 0, 0, -2, 0, 0, -2, 0, 0, -2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[43].setRotationPoint(-37.0f, -25.0f, -6.0f);

		bodyModel[44] = new ModelRendererTurbo(this, 249, 46, textureX, textureY); // Box 105
		bodyModel[44].addBox(0, 0, 0, 112, 0, 15, 0f);
		bodyModel[44].setRotationPoint(-53.0f, -23.5f, -7.5f);

		bodyModel[45] = new ModelRendererTurbo(this, 233, 112, textureX, textureY); // Box 81
		bodyModel[45].addBox(0, 0, 0, 0, 1, 15, 0f);
		bodyModel[45].setRotationPoint(-53.0f, -23.5f, -7.5f);

		bodyModel[46] = new ModelRendererTurbo(this, 290, 110, textureX, textureY); // Box 81
		bodyModel[46].addBox(0, 0, 0, 0, 1, 15, 0f);
		bodyModel[46].setRotationPoint(-49.0f, -23.5f, -7.5f);

		bodyModel[47] = new ModelRendererTurbo(this, 217, 110, textureX, textureY); // Box 81
		bodyModel[47].addBox(0, 0, 0, 0, 1, 15, 0f);
		bodyModel[47].setRotationPoint(-45.0f, -23.5f, -7.5f);

		bodyModel[48] = new ModelRendererTurbo(this, 186, 110, textureX, textureY); // Box 81
		bodyModel[48].addBox(0, 0, 0, 0, 1, 15, 0f);
		bodyModel[48].setRotationPoint(-41.0f, -23.5f, -7.5f);

		bodyModel[49] = new ModelRendererTurbo(this, 155, 110, textureX, textureY); // Box 81
		bodyModel[49].addBox(0, 0, 0, 0, 1, 15, 0f);
		bodyModel[49].setRotationPoint(-13.0f, -23.5f, -7.5f);

		bodyModel[50] = new ModelRendererTurbo(this, 124, 110, textureX, textureY); // Box 81
		bodyModel[50].addBox(0, 0, 0, 0, 1, 15, 0f);
		bodyModel[50].setRotationPoint(-9.0f, -23.5f, -7.5f);

		bodyModel[51] = new ModelRendererTurbo(this, 93, 110, textureX, textureY); // Box 81
		bodyModel[51].addBox(0, 0, 0, 0, 1, 15, 0f);
		bodyModel[51].setRotationPoint(-5.0f, -23.5f, -7.5f);

		bodyModel[52] = new ModelRendererTurbo(this, 62, 110, textureX, textureY); // Box 81
		bodyModel[52].addBox(0, 0, 0, 0, 1, 15, 0f);
		bodyModel[52].setRotationPoint(-1.0f, -23.5f, -7.5f);

		bodyModel[53] = new ModelRendererTurbo(this, 31, 110, textureX, textureY); // Box 81
		bodyModel[53].addBox(0, 0, 0, 0, 1, 15, 0f);
		bodyModel[53].setRotationPoint(3.0f, -23.5f, -7.5f);

		bodyModel[54] = new ModelRendererTurbo(this, 0, 110, textureX, textureY); // Box 81
		bodyModel[54].addBox(0, 0, 0, 0, 1, 15, 0f);
		bodyModel[54].setRotationPoint(7.0f, -23.5f, -7.5f);

		bodyModel[55] = new ModelRendererTurbo(this, 274, 108, textureX, textureY); // Box 81
		bodyModel[55].addBox(0, 0, 0, 0, 1, 15, 0f);
		bodyModel[55].setRotationPoint(11.0f, -23.5f, -7.5f);

		bodyModel[56] = new ModelRendererTurbo(this, 479, 106, textureX, textureY); // Box 81
		bodyModel[56].addBox(0, 0, 0, 0, 1, 15, 0f);
		bodyModel[56].setRotationPoint(15.0f, -23.5f, -7.5f);

		bodyModel[57] = new ModelRendererTurbo(this, 472, 89, textureX, textureY); // Box 81
		bodyModel[57].addBox(0, 0, 0, 0, 1, 15, 0f);
		bodyModel[57].setRotationPoint(43.0f, -23.5f, -7.5f);

		bodyModel[58] = new ModelRendererTurbo(this, 419, 87, textureX, textureY); // Box 81
		bodyModel[58].addBox(0, 0, 0, 0, 1, 15, 0f);
		bodyModel[58].setRotationPoint(47.0f, -23.5f, -7.5f);

		bodyModel[59] = new ModelRendererTurbo(this, 478, 72, textureX, textureY); // Box 81
		bodyModel[59].addBox(0, 0, 0, 0, 1, 15, 0f);
		bodyModel[59].setRotationPoint(51.0f, -23.5f, -7.5f);

		bodyModel[60] = new ModelRendererTurbo(this, 342, 113, textureX, textureY);
		bodyModel[60].flip = true;
		bodyModel[60].addCylinder(0, 0, 0, 2.5f, 8, 8, 1, 1, 3);
		bodyModel[60].setRotationPoint(12.5f, 3.5f, 8.5f);

		bodyModel[61] = new ModelRendererTurbo(this, 321, 96, textureX, textureY);
		bodyModel[61].flip = true;
		bodyModel[61].addCylinder(0, 0, 0, 2.5f, 0.75f, 8, 1, 0, 2);
		bodyModel[61].setRotationPoint(11.75f, 3.5f, 8.5f);

		bodyModel[62] = new ModelRendererTurbo(this, 310, 96, textureX, textureY);
		bodyModel[62].flip = true;
		bodyModel[62].addCylinder(0, 0, 0, 2.5f, 0.75f, 8, 1, 0, 3);
		bodyModel[62].setRotationPoint(20.5f, 3.5f, 8.5f);

		bodyModel[63] = new ModelRendererTurbo(this, 270, 82, textureX, textureY);
		bodyModel[63].flip = true;
		bodyModel[63].addCylinder(0, 0, 0, 2.5f, 0.75f, 8, 1, 0, 2);
		bodyModel[63].setRotationPoint(11.75f, 3.5f, -8.5f);

		bodyModel[64] = new ModelRendererTurbo(this, 494, 68, textureX, textureY);
		bodyModel[64].flip = true;
		bodyModel[64].addCylinder(0, 0, 0, 2.5f, 0.75f, 8, 1, 0, 3);
		bodyModel[64].setRotationPoint(20.5f, 3.5f, -8.5f);

		bodyModel[65] = new ModelRendererTurbo(this, 422, 130, textureX, textureY);
		bodyModel[65].flip = true;
		bodyModel[65].addCylinder(0, 0, 0, 2.5f, 8, 8, 1, 1, 3);
		bodyModel[65].setRotationPoint(12.5f, 3.5f, -8.5f);

		bodyModel[66] = new ModelRendererTurbo(this, 398, 78, textureX, textureY); // Back Top Lamp
		bodyModel[66].flip = true;
		bodyModel[66].addCylinder(0, 0, 0, 1.75f, 1, 8, 1, 1, 3);
		bodyModel[66].setRotationPoint(-65.5f, -22.0f, 0.0f);

		bodyModel[67] = new ModelRendererTurbo(this, 453, 87, textureX, textureY); // Back Right Lamp
		bodyModel[67].flip = true;
		bodyModel[67].addCylinder(0, 0, 0, 1.75f, 2, 8, 1, 1, 3);
		bodyModel[67].setRotationPoint(-65.0f, -4.0f, -8.0f);

		bodyModel[68] = new ModelRendererTurbo(this, 437, 87, textureX, textureY); // Back Left Lamp
		bodyModel[68].flip = true;
		bodyModel[68].addCylinder(0, 0, 0, 1.75f, 2, 8, 1, 1, 3);
		bodyModel[68].setRotationPoint(-65.0f, -4.0f, 8.0f);

		bodyModel[69] = new ModelRendererTurbo(this, 419, 87, textureX, textureY); // Front Left Lamp
		bodyModel[69].flip = true;
		bodyModel[69].addCylinder(0, 0, 0, 1.75f, 2, 8, 1, 1, 3);
		bodyModel[69].setRotationPoint(70.0f, -4.0f, -8.0f);

		bodyModel[70] = new ModelRendererTurbo(this, 281, 82, textureX, textureY); // Front Right Lamp
		bodyModel[70].flip = true;
		bodyModel[70].addCylinder(0, 0, 0, 1.75f, 2, 8, 1, 1, 3);
		bodyModel[70].setRotationPoint(70.0f, -4.0f, 8.0f);

		bodyModel[71] = new ModelRendererTurbo(this, 247, 79, textureX, textureY);
		bodyModel[71].addBox(0, 0, 0, 1, 3, 3, 0f);
		bodyModel[71].setRotationPoint(-66.625f, -8.0f, -1.5f);

		bodyModel[72] = new ModelRendererTurbo(this, 357, 62, textureX, textureY);
		bodyModel[72].addBox(0, 0, 0, 1, 2, 1, 0f);
		bodyModel[72].setRotationPoint(-67.625f, -6.5f, 0.0f);

		bodyModel[73] = new ModelRendererTurbo(this, 350, 62, textureX, textureY);
		bodyModel[73].addBox(0, 0, 0, 1, 2, 1, 0f);
		bodyModel[73].setRotationPoint(-67.625f, -7.5f, -1.0f);

		bodyModel[74] = new ModelRendererTurbo(this, 502, 72, textureX, textureY);
		bodyModel[74].addBox(0, 0, 0, 1, 3, 3, 0f);
		bodyModel[74].setRotationPoint(72.625f, -8.0f, -1.5f);

		bodyModel[75] = new ModelRendererTurbo(this, 484, 37, textureX, textureY);
		bodyModel[75].addBox(0, 0, 0, 1, 2, 1, 0f);
		bodyModel[75].setRotationPoint(73.625f, -7.5f, 0.0f);

		bodyModel[76] = new ModelRendererTurbo(this, 294, 37, textureX, textureY);
		bodyModel[76].addBox(0, 0, 0, 1, 2, 1, 0f);
		bodyModel[76].setRotationPoint(73.625f, -6.5f, -1.0f);

		bodyModel[77] = new ModelRendererTurbo(this, 108, 110, textureX, textureY); // Box 108cp
		bodyModel[77].addShapeBox(0, 0, 0, 3, 3, 10, 0, 0, 0, 0, -2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -3, 0, 0, -1, 0, 0, 0, 0, 0);
		bodyModel[77].setRotationPoint(69.5f, -5.0f, -10.0f);

		bodyModel[78] = new ModelRendererTurbo(this, 81, 110, textureX, textureY); // Box 108cp
		bodyModel[78].addShapeBox(0, 0, 0, 3, 3, 10, 0, 0, 0, 0, 0, 0, 0, -2, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -3, 0, 0, 0, 0, 0);
		bodyModel[78].setRotationPoint(69.5f, -5.0f, 0.0f);

		bodyModel[79] = new ModelRendererTurbo(this, 54, 110, textureX, textureY); // Box 108cp
		bodyModel[79].addShapeBox(0, 0, 0, 3, 3, 10, 0, -2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -3, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0);
		bodyModel[79].setRotationPoint(-65.5f, -5.0f, -10.0f);

		bodyModel[80] = new ModelRendererTurbo(this, 27, 110, textureX, textureY); // Box 108cp
		bodyModel[80].addShapeBox(0, 0, 0, 3, 3, 10, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -2, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, -3, 0, 0);
		bodyModel[80].setRotationPoint(-65.5f, -5.0f, 0.0f);

		bodyModel[81] = new ModelRendererTurbo(this, 247, 79, textureX, textureY); // Box 108cp
		bodyModel[81].addShapeBox(0, 0, 0, 6, 5, 10, 0, 0, 0, 0, 0, 0, 0, -1.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -2.5f, 0, 0, 0, 0, 0);
		bodyModel[81].setRotationPoint(67.0f, -10.0f, 0.0f);

		bodyModel[82] = new ModelRendererTurbo(this, 460, 68, textureX, textureY); // Box 108cp
		bodyModel[82].addShapeBox(0, 0, 0, 6, 5, 10, 0, 0, 0, 0, -1.5f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -2.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[82].setRotationPoint(67.0f, -10.0f, -10.0f);

		bodyModel[83] = new ModelRendererTurbo(this, 0, 110, textureX, textureY);
		bodyModel[83].addShapeBox(0, 0, 0, 3, 2, 10, 0, -0.5f, 0, 0, -1, 0, 0, 0, 0, 0, -0.5f, 0, 0, 0.25f, 0, 0, -2, 0, 0, 0, 0, 0, 0.25f, 0, 0);
		bodyModel[83].setRotationPoint(70.0f, -12.0f, -10.0f);

		bodyModel[84] = new ModelRendererTurbo(this, 274, 108, textureX, textureY);
		bodyModel[84].addShapeBox(0, 0, 0, 3, 2, 10, 0, -0.5f, 0, 0, 0, 0, 0, -1, 0, 0, -0.5f, 0, 0, 0.25f, 0, 0, 0, 0, 0, -2, 0, 0, 0.25f, 0, 0);
		bodyModel[84].setRotationPoint(70.0f, -12.0f, 0.0f);

		bodyModel[85] = new ModelRendererTurbo(this, 270, 62, textureX, textureY);
		bodyModel[85].addBox(-1.5f, 0, -1.5f, 3, 0, 3, 0f);
		bodyModel[85].setRotationPoint(68.5f, -10.25f, -5.0f);

		bodyModel[86] = new ModelRendererTurbo(this, 411, 37, textureX, textureY);
		bodyModel[86].addBox(0, 0, 0, 5, 1, 5, 0f);
		bodyModel[86].setRotationPoint(60.0f, -8.0f, -7.5f);

		bodyModel[87] = new ModelRendererTurbo(this, 502, 57, textureX, textureY);
		bodyModel[87].addBox(0, 0, 0, 2, 2, 2, 0f);
		bodyModel[87].setRotationPoint(61.5f, -7.0f, -6.0f);

		bodyModel[88] = new ModelRendererTurbo(this, 291, 108, textureX, textureY);
		bodyModel[88].addShapeBox(0, 0, 0, 1, 4, 5, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[88].setRotationPoint(60.0f, -12.0f, -7.5f);

		bodyModel[89] = new ModelRendererTurbo(this, 288, 38, textureX, textureY); // Box 108cp
		bodyModel[89].addShapeBox(0, 0, 0, 1, 1, 3, 0, -0.25f, 0, 0, 0, 0, 0, 0, 0, 0, -0.25f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[89].setRotationPoint(70.5f, -13.0f, -1.5f);

		bodyModel[90] = new ModelRendererTurbo(this, 322, 22, textureX, textureY); // Box 108cp
		bodyModel[90].addShapeBox(0, 0, 0, 1, 1, 1, 0, -0.25f, 0, -1, 0, 0, -1, 0, 0, 0, -0.25f, 0, 0, 0, 0, -0.25f, 0, 0, -0.25f, 0, 0, 0, 0, 0, 0);
		bodyModel[90].setRotationPoint(70.5f, -13.0f, -2.5f);

		bodyModel[91] = new ModelRendererTurbo(this, 317, 22, textureX, textureY); // Box 108cp
		bodyModel[91].addShapeBox(0, 0, 0, 1, 1, 1, 0, -0.25f, 0, 0, 0, 0, 0, 0, 0, -1, -0.25f, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, -0.25f, 0, 0, -0.25f);
		bodyModel[91].setRotationPoint(70.5f, -13.0f, 1.5f);

		bodyModel[92] = new ModelRendererTurbo(this, 426, 104, textureX, textureY);
		bodyModel[92].addBox(0, 0, 0, 0.75f, 2, 2, 0f, 1F);
		bodyModel[92].setRotationPoint(66.25f, -10.0f, -1.0f);

		bodyModel[93] = new ModelRendererTurbo(this, 389, 62, textureX, textureY); // Box 108cp
		bodyModel[93].addShapeBox(0, 0, 0, 6, 5, 10, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -2.5f, 0, 0);
		bodyModel[93].setRotationPoint(-66.0f, -10.0f, 0.0f);

		bodyModel[94] = new ModelRendererTurbo(this, 479, 52, textureX, textureY); // Box 108cp
		bodyModel[94].addShapeBox(0, 0, 0, 6, 5, 10, 0, -1.5f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -2.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0);
		bodyModel[94].setRotationPoint(-66.0f, -10.0f, -10.0f);

		bodyModel[95] = new ModelRendererTurbo(this, 484, 106, textureX, textureY);
		bodyModel[95].addShapeBox(0, 0, 0, 3, 2, 10, 0, -1, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0, -2, 0, 0, 0.25f, 0, 0, 0.25f, 0, 0, 0, 0, 0);
		bodyModel[95].setRotationPoint(-66.0f, -12.0f, -10.0f);

		bodyModel[96] = new ModelRendererTurbo(this, 436, 89, textureX, textureY);
		bodyModel[96].addShapeBox(0, 0, 0, 3, 2, 10, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -1, 0, 0, 0, 0, 0, 0.25f, 0, 0, 0.25f, 0, 0, -2, 0, 0);
		bodyModel[96].setRotationPoint(-66.0f, -12.0f, 0.0f);

		bodyModel[97] = new ModelRendererTurbo(this, 281, 37, textureX, textureY);
		bodyModel[97].addBox(-1.5f, 0, -1.5f, 3, 0, 3, 0f);
		bodyModel[97].setRotationPoint(-61.5f, -10.25f, 5.0f);

		bodyModel[98] = new ModelRendererTurbo(this, 390, 37, textureX, textureY);
		bodyModel[98].addBox(0, 0, 0, 5, 1, 5, 0f);
		bodyModel[98].setRotationPoint(-58.0f, -8.0f, 2.5f);

		bodyModel[99] = new ModelRendererTurbo(this, 444, 37, textureX, textureY);
		bodyModel[99].addBox(0, 0, 0, 2, 2, 2, 0f);
		bodyModel[99].setRotationPoint(-56.5f, -7.0f, 4.0f);

		bodyModel[100] = new ModelRendererTurbo(this, 275, 90, textureX, textureY);
		bodyModel[100].addShapeBox(0, 0, 0, 1, 4, 5, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[100].setRotationPoint(-54.0f, -12.0f, 2.5f);

		bodyModel[101] = new ModelRendererTurbo(this, 427, 37, textureX, textureY); // Box 108cp
		bodyModel[101].addShapeBox(0, 0, 0, 1, 1, 3, 0, 0, 0, 0, -0.25f, 0, 0, -0.25f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[101].setRotationPoint(-64.5f, -13.0f, -1.5f);

		bodyModel[102] = new ModelRendererTurbo(this, 312, 22, textureX, textureY); // Box 108cp
		bodyModel[102].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0, 0, -1, -0.25f, 0, -1, -0.25f, 0, 0, 0, 0, 0, 0, 0, -0.25f, 0, 0, -0.25f, 0, 0, 0, 0, 0, 0);
		bodyModel[102].setRotationPoint(-64.5f, -13.0f, -2.5f);

		bodyModel[103] = new ModelRendererTurbo(this, 307, 22, textureX, textureY); // Box 108cp
		bodyModel[103].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0, 0, 0, -0.25f, 0, 0, -0.25f, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, -0.25f, 0, 0, -0.25f);
		bodyModel[103].setRotationPoint(-64.5f, -13.0f, 1.5f);

		bodyModel[104] = new ModelRendererTurbo(this, 419, 104, textureX, textureY);
		bodyModel[104].addBox(0, 0, 0, 0.75f, 2, 2, 0f, 1F);
		bodyModel[104].setRotationPoint(-60.0f, -10.0f, -1.0f);

		bodyModel[105] = new ModelRendererTurbo(this, 499, 92, textureX, textureY);
		bodyModel[105].addBox(0, 0, 0, 0.5f, 3, 5, 0f, 1F);
		bodyModel[105].setRotationPoint(76.5f, 0.25f, 4.0f);

		bodyModel[106] = new ModelRendererTurbo(this, 254, 95, textureX, textureY);
		bodyModel[106].addBox(0, 0, 0, 1.5f, 1.5f, 1.5f, 0f, 1F);
		bodyModel[106].setRotationPoint(75.0f, 1.0f, 5.75f);

		bodyModel[107] = new ModelRendererTurbo(this, 389, 78, textureX, textureY);
		bodyModel[107].addBox(0, 0, 0, 2, 1.75f, 1.75f, 0f, 1F);
		bodyModel[107].setRotationPoint(73.0f, 0.875f, 5.625f);

		bodyModel[108] = new ModelRendererTurbo(this, 350, 62, textureX, textureY);
		bodyModel[108].addBox(0, 0, 0, 0.5f, 3, 5, 0f, 1F);
		bodyModel[108].setRotationPoint(76.5f, 0.25f, -9.0f);

		bodyModel[109] = new ModelRendererTurbo(this, 247, 95, textureX, textureY);
		bodyModel[109].addBox(0, 0, 0, 1.5f, 1.5f, 1.5f, 0f, 1F);
		bodyModel[109].setRotationPoint(75.0f, 1.0f, -7.25f);

		bodyModel[110] = new ModelRendererTurbo(this, 483, 73, textureX, textureY);
		bodyModel[110].addBox(0, 0, 0, 2, 1.75f, 1.75f, 0f, 1F);
		bodyModel[110].setRotationPoint(73.0f, 0.875f, -7.375f);

		bodyModel[111] = new ModelRendererTurbo(this, 500, 12, textureX, textureY);
		bodyModel[111].addBox(0, 0, 0, 0.5f, 3, 5, 0f, 1F);
		bodyModel[111].setRotationPoint(-70.0f, 0.25f, 4.0f);

		bodyModel[112] = new ModelRendererTurbo(this, 505, 68, textureX, textureY);
		bodyModel[112].addBox(0, 0, 0, 1.5f, 1.5f, 1.5f, 0f, 1F);
		bodyModel[112].setRotationPoint(-69.5f, 1.0f, 5.75f);

		bodyModel[113] = new ModelRendererTurbo(this, 460, 73, textureX, textureY);
		bodyModel[113].addBox(0, 0, 0, 2, 1.75f, 1.75f, 0f, 1F);
		bodyModel[113].setRotationPoint(-68.0f, 0.875f, 5.625f);

		bodyModel[114] = new ModelRendererTurbo(this, 285, 8, textureX, textureY);
		bodyModel[114].addBox(0, 0, 0, 0.5f, 3, 5, 0f, 1F);
		bodyModel[114].setRotationPoint(-70.0f, 0.25f, -9.0f);

		bodyModel[115] = new ModelRendererTurbo(this, 389, 68, textureX, textureY);
		bodyModel[115].addBox(0, 0, 0, 1.5f, 1.5f, 1.5f, 0f, 1F);
		bodyModel[115].setRotationPoint(-69.5f, 1.0f, -7.25f);

		bodyModel[116] = new ModelRendererTurbo(this, 422, 72, textureX, textureY);
		bodyModel[116].addBox(0, 0, 0, 2, 1.75f, 1.75f, 0f, 1F);
		bodyModel[116].setRotationPoint(-68.0f, 0.825f, -7.375f);

		bodyModel[117] = new ModelRendererTurbo(this, 450, 102, textureX, textureY);
		bodyModel[117].addShapeBox(0, 0, 0, 3, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, 0, 1, 0, 0, 1, 0, 0, -1, -1, 0);
		bodyModel[117].setRotationPoint(69.0f, 3.0f, -10.0f);

		bodyModel[118] = new ModelRendererTurbo(this, 446, 113, textureX, textureY);
		bodyModel[118].addShapeBox(0, 0, 0, 0, 4, 10, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, -1, 0, 0, -1, 0, 0, 1, 0, 0, 2, 0, 0, -2, 0, 0);
		bodyModel[118].setRotationPoint(72.0f, 3.0f, -10.0f);

		bodyModel[119] = new ModelRendererTurbo(this, 453, 94, textureX, textureY);
		bodyModel[119].addShapeBox(0, 0, 0, 3, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, 0, 1, 0, 0, 1, 0, 0, -1, -1, 0);
		bodyModel[119].setRotationPoint(69.0f, 3.0f, 10.0f);

		bodyModel[120] = new ModelRendererTurbo(this, 425, 113, textureX, textureY);
		bodyModel[120].addShapeBox(0, 0, 0, 0, 4, 10, 0, -1, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, -2, 0, 0, 2, 0, 0, 1, 0, 0, -1, 0, 0);
		bodyModel[120].setRotationPoint(72.0f, 3.0f, 0.0f);

		bodyModel[121] = new ModelRendererTurbo(this, 382, 98, textureX, textureY);
		bodyModel[121].addShapeBox(0, 0, 0, 0, 1, 9, 0, 0, 0, 0, 0, 0, 0, -0.90625f, 0, 0, 0.90625f, 0, 0, -0.25f, 0, 0, 0.25f, 0, 0, -0.625f, 0, 0, 0.625f, 0, 0);
		bodyModel[121].setRotationPoint(74.0f, 7.0f, 0.0f);

		bodyModel[122] = new ModelRendererTurbo(this, 353, 98, textureX, textureY);
		bodyModel[122].addShapeBox(0, 0, 0, 0, 1, 9, 0, 0.90625f, 0, 0, -0.90625f, 0, 0, 0, 0, 0, 0, 0, 0, 0.625f, 0, 0, -0.625f, 0, 0, 0.25f, 0, 0, -0.25f, 0, 0);
		bodyModel[122].setRotationPoint(74.0f, 7.0f, -9.0f);

		bodyModel[123] = new ModelRendererTurbo(this, 331, 82, textureX, textureY);
		bodyModel[123].addShapeBox(0, 0, 0, 3, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, -1, -1, 0, -1, -1, 0, 1, 0, 0);
		bodyModel[123].setRotationPoint(-65.0f, 3.0f, -10.0f);

		bodyModel[124] = new ModelRendererTurbo(this, 412, 68, textureX, textureY);
		bodyModel[124].addShapeBox(0, 0, 0, 0, 4, 10, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 1, 0, 0, 1, 0, 0, -1, 0, 0, -2, 0, 0, 2, 0, 0);
		bodyModel[124].setRotationPoint(-65.0f, 3.0f, -10.0f);

		bodyModel[125] = new ModelRendererTurbo(this, 502, 79, textureX, textureY);
		bodyModel[125].addShapeBox(0, 0, 0, 3, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, -1, -1, 0, -1, -1, 0, 1, 0, 0);
		bodyModel[125].setRotationPoint(-65.0f, 3.0f, 10.0f);

		bodyModel[126] = new ModelRendererTurbo(this, 249, 52, textureX, textureY);
		bodyModel[126].addShapeBox(0, 0, 0, 0, 4, 10, 0, 1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, -2, 0, 0, -1, 0, 0, 1, 0, 0);
		bodyModel[126].setRotationPoint(-65.0f, 3.0f, 0.0f);

		bodyModel[127] = new ModelRendererTurbo(this, 490, 92, textureX, textureY);
		bodyModel[127].addShapeBox(0, 0, 0, 0, 1, 9, 0, 0, 0, 0, 0, 0, 0, 0.90625f, 0, 0, -0.90625f, 0, 0, 0.25f, 0, 0, -0.25f, 0, 0, 0.625f, 0, 0, -0.625f, 0, 0);
		bodyModel[127].setRotationPoint(-67.0f, 7.0f, 0.0f);

		bodyModel[128] = new ModelRendererTurbo(this, 0, 79, textureX, textureY);
		bodyModel[128].addShapeBox(0, 0, 0, 0, 1, 9, 0, -0.90625f, 0, 0, 0.90625f, 0, 0, 0, 0, 0, 0, 0, 0, -0.625f, 0, 0, 0.625f, 0, 0, -0.25f, 0, 0, 0.25f, 0, 0);
		bodyModel[128].setRotationPoint(-67.0f, 7.0f, -9.0f);

		bodyModel[129] = new ModelRendererTurbo(this, 457, 102, textureX, textureY);
		bodyModel[129].addShapeBox(0, 0, 0, 1, 3, 1.5f, 0, 0, 0, 0, -0.75f, -0.75f, -0.75f, -0.75f, -0.75f, -0.75f, 0, 0, 0, 0, 0, 0, -0.75f, -0.75f, -0.75f, -0.75f, -0.75f, -0.75f, 0, 0, 0);
		bodyModel[129].setRotationPoint(69.5f, -16.0f, 11.0f);
		bodyModel[129].rotateAngleY = -0.27925268f;

		bodyModel[130] = new ModelRendererTurbo(this, 420, 18, textureX, textureY);
		bodyModel[130].addBox(0, 0, 0, 1, 1, 1, 0f);
		bodyModel[130].setRotationPoint(0.0f, 2.0f, 0.0f);

		bodyModel[131] = new ModelRendererTurbo(this, 291, 17, textureX, textureY);
		bodyModel[131].addShapeBox(0, 0, 0, 2, 0.25f, 0.25f, 0, 0, 0, 0, -1, 0, 1.5f, -1, 0, -1.5f, 0, 0, 0, 0, 0, 0, -1, 0, 1.5f, -1, 0, -1.5f, 0, 0, 0);
		bodyModel[131].setRotationPoint(69.5f, -14.75f, 11.65625f);
		bodyModel[131].rotateAngleY = -0.27925268f;

		bodyModel[132] = new ModelRendererTurbo(this, 506, 89, textureX, textureY);
		bodyModel[132].addShapeBox(0, 0, 0, 1, 3, 1.5f, 0, 0, 0, 0, -0.75f, -0.75f, -0.75f, -0.75f, -0.75f, -0.75f, 0, 0, 0, 0, 0, 0, -0.75f, -0.75f, -0.75f, -0.75f, -0.75f, -0.75f, 0, 0, 0);
		bodyModel[132].setRotationPoint(69.0938f, -16.0f, -12.4375f);
		bodyModel[132].rotateAngleY = 0.27925268f;

		bodyModel[133] = new ModelRendererTurbo(this, 285, 17, textureX, textureY);
		bodyModel[133].addShapeBox(0, 0, 0, 2, 0.25f, 0.25f, 0, 0, 0, 0, -1, 0, -1.5f, -1, 0, 1.5f, 0, 0, 0, 0, 0, 0, -1, 0, -1.5f, -1, 0, 1.5f, 0, 0, 0);
		bodyModel[133].setRotationPoint(69.5f, -14.75f, -11.84375f);
		bodyModel[133].rotateAngleY = 0.27925268f;

		bodyModel[134] = new ModelRendererTurbo(this, 283, 89, textureX, textureY);
		bodyModel[134].addShapeBox(0, 0, 0, 1, 3, 1.5f, 0, -0.75f, -0.75f, -0.75f, 0, 0, 0, 0, 0, 0, -0.75f, -0.75f, -0.75f, -0.75f, -0.75f, -0.75f, 0, 0, 0, 0, 0, 0, -0.75f, -0.75f, -0.75f);
		bodyModel[134].setRotationPoint(-63.46875f, -16.0f, 11.25f);
		bodyModel[134].rotateAngleY = 0.27925268f;

		bodyModel[135] = new ModelRendererTurbo(this, 416, 16, textureX, textureY);
		bodyModel[135].addShapeBox(0, 0, 0, 2, 0.25f, 0.25f, 0, -1, 0, 1.5f, 0, 0, 0, 0, 0, 0, -1, 0, -1.5f, -1, 0, 1.5f, 0, 0, 0, 0, 0, 0, -1, 0, -1.5f);
		bodyModel[135].setRotationPoint(-64.375f, -14.75f, 12.21875f);
		bodyModel[135].rotateAngleY = 0.27925268f;

		bodyModel[136] = new ModelRendererTurbo(this, 406, 78, textureX, textureY);
		bodyModel[136].addShapeBox(0, 0, 0, 1, 3, 1.5f, 0, -0.75f, -0.75f, -0.75f, 0, 0, 0, 0, 0, 0, -0.75f, -0.75f, -0.75f, -0.75f, -0.75f, -0.75f, 0, 0, 0, 0, 0, 0, -0.75f, -0.75f, -0.75f);
		bodyModel[136].setRotationPoint(-63.0625f, -16.0f, -12.71875f);
		bodyModel[136].rotateAngleY = -0.27925268f;

		bodyModel[137] = new ModelRendererTurbo(this, 483, 6, textureX, textureY);
		bodyModel[137].addShapeBox(0, 0, 0, 2, 0.25f, 0.25f, 0, -1, 0, -1.5f, 0, 0, 0, 0, 0, 0, -1, 0, 1.5f, -1, 0, -1.5f, 0, 0, 0, 0, 0, 0, -1, 0, 1.5f);
		bodyModel[137].setRotationPoint(-64.40625f, -14.75f, -12.40625f);
		bodyModel[137].rotateAngleY = -0.27925268f;

		bodyModel[138] = new ModelRendererTurbo(this, 472, 89, textureX, textureY); // Box 66cp
		bodyModel[138].addShapeBox(0, 0, 0, 4, 2, 9, 0, -2.5f, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -2.135f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0);
		bodyModel[138].setRotationPoint(-66.0f, -22.0f, -9.0f);

		bodyModel[139] = new ModelRendererTurbo(this, 483, 68, textureX, textureY); // Box 66cp
		bodyModel[139].addShapeBox(0, 0, 0, 3, 2, 2, 0, -1.5f, 0, -2, 0, 0, -2, 0, 0, 0, -1.5f, 0, 0, -1.5f, 0, 0, 0, 0, 0, 0, 0, 0, -1.135f, 0, 0);
		bodyModel[139].setRotationPoint(-65.0f, -22.0f, -11.0f);

		bodyModel[140] = new ModelRendererTurbo(this, 419, 87, textureX, textureY); // Box 66cp
		bodyModel[140].addShapeBox(0, 0, 0, 4, 2, 9, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, -2.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -2.135f, 0, 0);
		bodyModel[140].setRotationPoint(-66.0f, -22.0f, 0.0f);

		bodyModel[141] = new ModelRendererTurbo(this, 271, 66, textureX, textureY); // Box 66cp
		bodyModel[141].addShapeBox(0, 0, 0, 3, 2, 2, 0, -1.5f, 0, 0, 0, 0, 0, 0, 0, -2, -1.5f, 0, -2, -1.135f, 0, 0, 0, 0, 0, 0, 0, 0, -1.5f, 0, 0);
		bodyModel[141].setRotationPoint(-65.0f, -22.0f, 9.0f);

		bodyModel[142] = new ModelRendererTurbo(this, 0, 60, textureX, textureY); // Box 67cp
		bodyModel[142].addShapeBox(0, 0, 0, 3, 2, 4, 0, -1.135f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.65f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[142].setRotationPoint(-65.0f, -24.0f, -4.0f);

		bodyModel[143] = new ModelRendererTurbo(this, 449, 37, textureX, textureY); // Box 67cp
		bodyModel[143].addShapeBox(0, 0, 0, 3, 2, 5, 0, -1.5f, -2, 0, 0, -2, 0, 0, 0, 0, -1.125f, 0, 0, -1.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.65f, 0, 0);
		bodyModel[143].setRotationPoint(-65.0f, -24.0f, -9.0f);

		bodyModel[144] = new ModelRendererTurbo(this, 249, 53, textureX, textureY); // Box 67cp
		bodyModel[144].addShapeBox(0, 0, 0, 3, 2, 4, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -1.135f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.65f, 0, 0);
		bodyModel[144].setRotationPoint(-65.0f, -24.0f, 0.0f);

		bodyModel[145] = new ModelRendererTurbo(this, 432, 37, textureX, textureY); // Box 67cp
		bodyModel[145].addShapeBox(0, 0, 0, 3, 2, 5, 0, -1.125f, 0, 0, 0, 0, 0, 0, -2, 0, -1.5f, -2, 0, -0.65f, 0, 0, 0, 0, 0, 0, 0, 0, -1.5f, 0, 0);
		bodyModel[145].setRotationPoint(-65.0f, -24.0f, 4.0f);

		bodyModel[146] = new ModelRendererTurbo(this, 0, 33, textureX, textureY); // Box 67cp
		bodyModel[146].addShapeBox(0, 0, 0, 3, 2, 5, 0, 0, -2, 0, -1.5f, -2, 0, -1.125f, 0, 0, 0, 0, 0, 0, 0, 0, -1.5f, 0, 0, -0.65f, 0, 0, 0, 0, 0);
		bodyModel[146].setRotationPoint(69.0f, -24.0f, -9.0f);

		bodyModel[147] = new ModelRendererTurbo(this, 484, 75, textureX, textureY); // Box 66cp
		bodyModel[147].addShapeBox(0, 0, 0, 4, 2, 9, 0, 0, 0, 0, -2.5f, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, -2.135f, 0, 0, -0.5f, 0, 0, 0, 0, 0);
		bodyModel[147].setRotationPoint(69.0f, -22.0f, -9.0f);

		bodyModel[148] = new ModelRendererTurbo(this, 249, 46, textureX, textureY); // Box 67cp
		bodyModel[148].addShapeBox(0, 0, 0, 3, 2, 4, 0, 0, 0, 0, -1.135f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.65f, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[148].setRotationPoint(69.0f, -24.0f, -4.0f);

		bodyModel[149] = new ModelRendererTurbo(this, 466, 37, textureX, textureY); // Box 67cp
		bodyModel[149].addShapeBox(0, 0, 0, 3, 2, 4, 0, 0, 0, 0, -0.5f, 0, 0, -1.135f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.65f, 0, 0, 0, 0, 0);
		bodyModel[149].setRotationPoint(69.0f, -24.0f, 0.0f);

		bodyModel[150] = new ModelRendererTurbo(this, 483, 0, textureX, textureY); // Box 66cp
		bodyModel[150].addShapeBox(0, 0, 0, 4, 2, 9, 0, 0, 0, 0, -1, 0, 0, -2.5f, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -2.135f, 0, 0, 0, 0, 0);
		bodyModel[150].setRotationPoint(69.0f, -22.0f, 0.0f);

		bodyModel[151] = new ModelRendererTurbo(this, 0, 25, textureX, textureY); // Box 67cp
		bodyModel[151].addShapeBox(0, 0, 0, 3, 2, 5, 0, 0, 0, 0, -1.125f, 0, 0, -1.5f, -2, 0, 0, -2, 0, 0, 0, 0, -0.65f, 0, 0, -1.5f, 0, 0, 0, 0, 0);
		bodyModel[151].setRotationPoint(69.0f, -24.0f, 4.0f);

		bodyModel[152] = new ModelRendererTurbo(this, 460, 62, textureX, textureY); // Box 66cp
		bodyModel[152].addShapeBox(0, 0, 0, 3, 2, 2, 0, 0, 0, -2, -1.5f, 0, -2, -1.5f, 0, 0, 0, 0, 0, 0, 0, 0, -1.5f, 0, 0, -1.135f, 0, 0, 0, 0, 0);
		bodyModel[152].setRotationPoint(69.0f, -22.0f, -11.0f);

		bodyModel[153] = new ModelRendererTurbo(this, 501, 0, textureX, textureY); // Box 66cp
		bodyModel[153].addShapeBox(0, 0, 0, 3, 2, 2, 0, 0, 0, 0, -1.5f, 0, 0, -1.5f, 0, -2, 0, 0, -2, 0, 0, 0, -1.135f, 0, 0, -1.5f, 0, 0, 0, 0, 0);
		bodyModel[153].setRotationPoint(69.0f, -22.0f, 9.0f);

		bodyModel[154] = new ModelRendererTurbo(this, 420, 65, textureX, textureY); // Back Nameplate
		bodyModel[154].addBox(0, 0, 0, 1, 1, 5, 0f);
		bodyModel[154].setRotationPoint(-67.0f, -11.0f, -2.5f);
		bodyModel[154].rotateAngleZ = 0.20943952f;

		bodyModel[155] = new ModelRendererTurbo(this, 369, 126, textureX, textureY); // Box 81cp
		bodyModel[155].addBox(0, 0, 0, 0, 1, 15, 0f);
		bodyModel[155].setRotationPoint(55.0f, -23.5f, -7.5f);

		bodyModel[156] = new ModelRendererTurbo(this, 353, 124, textureX, textureY); // Box 81cp
		bodyModel[156].addBox(0, 0, 0, 0, 1, 15, 0f);
		bodyModel[156].setRotationPoint(59.0f, -23.5f, -7.5f);

		bodyModel[157] = new ModelRendererTurbo(this, 406, 37, textureX, textureY); // Box 61cp
		bodyModel[157].addBox(0, 0, 0, 2, 1, 2, 0f);
		bodyModel[157].setRotationPoint(42.0f, 0.0f, -1.0f);

		bodyModel[158] = new ModelRendererTurbo(this, 501, 5, textureX, textureY); // Box 61cp
		bodyModel[158].addBox(0, 0, 0, 2, 1, 2, 0f);
		bodyModel[158].setRotationPoint(-37.0f, 0.0f, -1.0f);

		bodyModel[159] = new ModelRendererTurbo(this, 476, 39, textureX, textureY); // Front Nameplate
		bodyModel[159].addBox(0, 0, 0, 1, 1, 5, 0f);
		bodyModel[159].setRotationPoint(73.0f, -11.0f, -2.5f);
		bodyModel[159].rotateAngleZ = -0.20943952f;

		bodyModel[160] = new ModelRendererTurbo(this, 471, 62, textureX, textureY); // Front Top Lamp
		bodyModel[160].flip = true;
		bodyModel[160].addCylinder(0, 0, 0, 1.75f, 1, 8, 1, 1, 3);
		bodyModel[160].setRotationPoint(71.5f, -22.0f, 0.0f);

		bodyModel[161] = new ModelRendererTurbo(this, 483, 21, textureX, textureY); // Box 1cp
		bodyModel[161].addBox(0, 0, 0, 9, 1, 1, 0f);
		bodyModel[161].setRotationPoint(-37.0f, -13.0f, -11.0f);

		bodyModel[162] = new ModelRendererTurbo(this, 462, 21, textureX, textureY); // Box 1cp
		bodyModel[162].addBox(0, 0, 0, 9, 1, 1, 0f);
		bodyModel[162].setRotationPoint(-26.0f, -13.0f, -11.0f);

		bodyModel[163] = new ModelRendererTurbo(this, 411, 130, textureX, textureY); // Box 1cp
		bodyModel[163].addShapeBox(0, 0, 0, 4, 12, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0);
		bodyModel[163].setRotationPoint(-43.0f, -19.0f, -11.0f);

		bodyModel[164] = new ModelRendererTurbo(this, 404, 113, textureX, textureY); // Box 1cp
		bodyModel[164].addShapeBox(0, 0, 0, 9, 12, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0);
		bodyModel[164].setRotationPoint(-37.0f, -19.0f, -11.0f);

		bodyModel[165] = new ModelRendererTurbo(this, 441, 21, textureX, textureY); // Box 1cp
		bodyModel[165].addShapeBox(0, 0, 0, 9, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0);
		bodyModel[165].setRotationPoint(-37.0f, -12.0f, -11.0f);

		bodyModel[166] = new ModelRendererTurbo(this, 321, 113, textureX, textureY); // Box 1cp
		bodyModel[166].addShapeBox(0, 0, 0, 9, 12, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0);
		bodyModel[166].setRotationPoint(-26.0f, -19.0f, -11.0f);

		bodyModel[167] = new ModelRendererTurbo(this, 420, 21, textureX, textureY); // Box 1cp
		bodyModel[167].addShapeBox(0, 0, 0, 9, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0);
		bodyModel[167].setRotationPoint(-26.0f, -12.0f, -11.0f);

		bodyModel[168] = new ModelRendererTurbo(this, 240, 110, textureX, textureY); // Box 1cp
		bodyModel[168].addShapeBox(0, 0, 0, 9, 12, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0);
		bodyModel[168].setRotationPoint(-12.0f, -19.0f, -11.0f);

		bodyModel[169] = new ModelRendererTurbo(this, 219, 110, textureX, textureY); // Box 1cp
		bodyModel[169].addShapeBox(0, 0, 0, 9, 12, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0);
		bodyModel[169].setRotationPoint(-1.0f, -19.0f, -11.0f);

		bodyModel[170] = new ModelRendererTurbo(this, 198, 110, textureX, textureY); // Box 1cp
		bodyModel[170].addShapeBox(0, 0, 0, 9, 12, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0);
		bodyModel[170].setRotationPoint(10.0f, -19.0f, -11.0f);

		bodyModel[171] = new ModelRendererTurbo(this, 177, 110, textureX, textureY); // Box 1cp
		bodyModel[171].addShapeBox(0, 0, 0, 9, 12, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0);
		bodyModel[171].setRotationPoint(24.0f, -19.0f, -11.0f);

		bodyModel[172] = new ModelRendererTurbo(this, 368, 124, textureX, textureY); // Box 1cp
		bodyModel[172].addShapeBox(0, 0, 0, 4, 12, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0);
		bodyModel[172].setRotationPoint(35.0f, -19.0f, -11.0f);

		bodyModel[173] = new ModelRendererTurbo(this, 0, 79, textureX, textureY); // Box 1cp
		bodyModel[173].addBox(0, 0, 0, 113, 10, 20, 0f);
		bodyModel[173].setRotationPoint(-53.0f, -20.0f, -10.0f);

		bodyModel[174] = new ModelRendererTurbo(this, 482, 123, textureX, textureY); // Box 1cp
		bodyModel[174].addShapeBox(0, 0, 0, 4, 12, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0);
		bodyModel[174].setRotationPoint(-43.0f, -19.0f, 10.0f);

		bodyModel[175] = new ModelRendererTurbo(this, 156, 110, textureX, textureY); // Box 1cp
		bodyModel[175].addShapeBox(0, 0, 0, 9, 12, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0);
		bodyModel[175].setRotationPoint(-37.0f, -19.0f, 10.0f);

		bodyModel[176] = new ModelRendererTurbo(this, 0, 17, textureX, textureY); // Box 1cp
		bodyModel[176].addShapeBox(0, 0, 0, 9, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0);
		bodyModel[176].setRotationPoint(-37.0f, -12.0f, 10.0f);

		bodyModel[177] = new ModelRendererTurbo(this, 395, 16, textureX, textureY); // Box 1cp
		bodyModel[177].addBox(0, 0, 0, 9, 1, 1, 0f);
		bodyModel[177].setRotationPoint(-37.0f, -13.0f, 10.0f);

		bodyModel[178] = new ModelRendererTurbo(this, 135, 110, textureX, textureY); // Box 1cp
		bodyModel[178].addShapeBox(0, 0, 0, 9, 12, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0);
		bodyModel[178].setRotationPoint(-26.0f, -19.0f, 10.0f);

		bodyModel[179] = new ModelRendererTurbo(this, 0, 14, textureX, textureY); // Box 1cp
		bodyModel[179].addBox(0, 0, 0, 9, 1, 1, 0f);
		bodyModel[179].setRotationPoint(-26.0f, -13.0f, 10.0f);

		bodyModel[180] = new ModelRendererTurbo(this, 483, 12, textureX, textureY); // Box 1cp
		bodyModel[180].addShapeBox(0, 0, 0, 9, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0);
		bodyModel[180].setRotationPoint(-26.0f, -12.0f, 10.0f);

		bodyModel[181] = new ModelRendererTurbo(this, 310, 82, textureX, textureY); // Box 1cp
		bodyModel[181].addShapeBox(0, 0, 0, 9, 12, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0);
		bodyModel[181].setRotationPoint(-12.0f, -19.0f, 10.0f);

		bodyModel[182] = new ModelRendererTurbo(this, 0, 46, textureX, textureY); // Box 1cp
		bodyModel[182].addShapeBox(0, 0, 0, 9, 12, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0);
		bodyModel[182].setRotationPoint(-1.0f, -19.0f, 10.0f);

		bodyModel[183] = new ModelRendererTurbo(this, 489, 37, textureX, textureY); // Box 1cp
		bodyModel[183].addShapeBox(0, 0, 0, 9, 12, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0);
		bodyModel[183].setRotationPoint(10.0f, -19.0f, 10.0f);

		bodyModel[184] = new ModelRendererTurbo(this, 0, 0, textureX, textureY); // Box 1cp
		bodyModel[184].addShapeBox(0, 0, 0, 9, 12, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0);
		bodyModel[184].setRotationPoint(24.0f, -19.0f, 10.0f);

		bodyModel[185] = new ModelRendererTurbo(this, 467, 113, textureX, textureY); // Box 1cp
		bodyModel[185].addShapeBox(0, 0, 0, 4, 12, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0, 0, -6, 0);
		bodyModel[185].setRotationPoint(35.0f, -19.0f, 10.0f);

		bodyModel[186] = new ModelRendererTurbo(this, 281, 34, textureX, textureY); // Box 1cp
		bodyModel[186].addBox(0, 0, 0, 113, 1, 1, 0f);
		bodyModel[186].setRotationPoint(-53.0f, -11.0f, 10.0f);

		bodyModel[187] = new ModelRendererTurbo(this, 385, 19, textureX, textureY); // Box 1cp
		bodyModel[187].addBox(0, 0, 0, 16, 2, 1, 0f);
		bodyModel[187].setRotationPoint(-53.0f, -13.0f, 10.0f);

		bodyModel[188] = new ModelRendererTurbo(this, 461, 37, textureX, textureY); // Box 1cp
		bodyModel[188].addBox(0, 0, 0, 2, 2, 1, 0f);
		bodyModel[188].setRotationPoint(-28.0f, -13.0f, 10.0f);

		bodyModel[189] = new ModelRendererTurbo(this, 285, 4, textureX, textureY); // Box 1cp
		bodyModel[189].addBox(0, 0, 0, 77, 2, 1, 0f);
		bodyModel[189].setRotationPoint(-17.0f, -13.0f, 10.0f);

		bodyModel[190] = new ModelRendererTurbo(this, 281, 31, textureX, textureY); // Box 1cp
		bodyModel[190].addBox(0, 0, 0, 113, 1, 1, 0f);
		bodyModel[190].setRotationPoint(-53.0f, -20.0f, 10.0f);

		bodyModel[191] = new ModelRendererTurbo(this, 367, 37, textureX, textureY); // Box 1cp
		bodyModel[191].addBox(0, 0, 0, 10, 6, 1, 0f);
		bodyModel[191].setRotationPoint(-53.0f, -19.0f, 10.0f);

		bodyModel[192] = new ModelRendererTurbo(this, 17, 110, textureX, textureY); // Box 1cp
		bodyModel[192].addBox(0, 0, 0, 2, 6, 1, 0f);
		bodyModel[192].setRotationPoint(-39.0f, -19.0f, 10.0f);

		bodyModel[193] = new ModelRendererTurbo(this, 389, 98, textureX, textureY); // Box 1cp
		bodyModel[193].addBox(0, 0, 0, 2, 6, 1, 0f);
		bodyModel[193].setRotationPoint(-28.0f, -19.0f, 10.0f);

		bodyModel[194] = new ModelRendererTurbo(this, 0, 90, textureX, textureY); // Box 1cp
		bodyModel[194].addBox(0, 0, 0, 5, 6, 1, 0f);
		bodyModel[194].setRotationPoint(-17.0f, -19.0f, 10.0f);

		bodyModel[195] = new ModelRendererTurbo(this, 382, 98, textureX, textureY); // Box 1cp
		bodyModel[195].addBox(0, 0, 0, 2, 6, 1, 0f);
		bodyModel[195].setRotationPoint(-3.0f, -19.0f, 10.0f);

		bodyModel[196] = new ModelRendererTurbo(this, 367, 98, textureX, textureY); // Box 1cp
		bodyModel[196].addBox(0, 0, 0, 2, 6, 1, 0f);
		bodyModel[196].setRotationPoint(8.0f, -19.0f, 10.0f);

		bodyModel[197] = new ModelRendererTurbo(this, 490, 89, textureX, textureY); // Box 1cp
		bodyModel[197].addBox(0, 0, 0, 5, 6, 1, 0f);
		bodyModel[197].setRotationPoint(19.0f, -19.0f, 10.0f);

		bodyModel[198] = new ModelRendererTurbo(this, 360, 98, textureX, textureY); // Box 1cp
		bodyModel[198].addBox(0, 0, 0, 2, 6, 1, 0f);
		bodyModel[198].setRotationPoint(33.0f, -19.0f, 10.0f);

		bodyModel[199] = new ModelRendererTurbo(this, 299, 37, textureX, textureY); // Box 1cp
		bodyModel[199].addBox(0, 0, 0, 21, 6, 1, 0f);
		bodyModel[199].setRotationPoint(39.0f, -19.0f, 10.0f);

		bodyModel[200] = new ModelRendererTurbo(this, 281, 28, textureX, textureY); // Box 1cp
		bodyModel[200].addBox(0, 0, 0, 113, 1, 1, 0f);
		bodyModel[200].setRotationPoint(-53.0f, -20.0f, -11.0f);

		bodyModel[201] = new ModelRendererTurbo(this, 395, 8, textureX, textureY); // Box 1cp
		bodyModel[201].addBox(0, 0, 0, 21, 6, 1, 0f);
		bodyModel[201].setRotationPoint(39.0f, -19.0f, -11.0f);

		bodyModel[202] = new ModelRendererTurbo(this, 353, 98, textureX, textureY); // Box 1cp
		bodyModel[202].addBox(0, 0, 0, 2, 6, 1, 0f);
		bodyModel[202].setRotationPoint(33.0f, -19.0f, -11.0f);

		bodyModel[203] = new ModelRendererTurbo(this, 0, 79, textureX, textureY); // Box 1cp
		bodyModel[203].addBox(0, 0, 0, 5, 6, 1, 0f);
		bodyModel[203].setRotationPoint(19.0f, -19.0f, -11.0f);

		bodyModel[204] = new ModelRendererTurbo(this, 267, 95, textureX, textureY); // Box 1cp
		bodyModel[204].addBox(0, 0, 0, 2, 6, 1, 0f);
		bodyModel[204].setRotationPoint(8.0f, -19.0f, -11.0f);

		bodyModel[205] = new ModelRendererTurbo(this, 13, 90, textureX, textureY); // Box 1cp
		bodyModel[205].addBox(0, 0, 0, 2, 6, 1, 0f);
		bodyModel[205].setRotationPoint(-3.0f, -19.0f, -11.0f);

		bodyModel[206] = new ModelRendererTurbo(this, 13, 79, textureX, textureY); // Box 1cp
		bodyModel[206].addBox(0, 0, 0, 2, 6, 1, 0f);
		bodyModel[206].setRotationPoint(-28.0f, -19.0f, -11.0f);

		bodyModel[207] = new ModelRendererTurbo(this, 15, 60, textureX, textureY); // Box 1cp
		bodyModel[207].addBox(0, 0, 0, 2, 6, 1, 0f);
		bodyModel[207].setRotationPoint(-39.0f, -19.0f, -11.0f);

		bodyModel[208] = new ModelRendererTurbo(this, 412, 62, textureX, textureY); // Box 1cp
		bodyModel[208].addBox(0, 0, 0, 5, 6, 1, 0f);
		bodyModel[208].setRotationPoint(-17.0f, -19.0f, -11.0f);

		bodyModel[209] = new ModelRendererTurbo(this, 344, 37, textureX, textureY); // Box 1cp
		bodyModel[209].addBox(0, 0, 0, 10, 6, 1, 0f);
		bodyModel[209].setRotationPoint(-53.0f, -19.0f, -11.0f);

		bodyModel[210] = new ModelRendererTurbo(this, 350, 19, textureX, textureY); // Box 1cp
		bodyModel[210].addBox(0, 0, 0, 16, 2, 1, 0f);
		bodyModel[210].setRotationPoint(-53.0f, -13.0f, -11.0f);

		bodyModel[211] = new ModelRendererTurbo(this, 281, 25, textureX, textureY); // Box 1cp
		bodyModel[211].addBox(0, 0, 0, 113, 1, 1, 0f);
		bodyModel[211].setRotationPoint(-53.0f, -11.0f, -11.0f);

		bodyModel[212] = new ModelRendererTurbo(this, 504, 21, textureX, textureY); // Box 1cp
		bodyModel[212].addBox(0, 0, 0, 2, 2, 1, 0f);
		bodyModel[212].setRotationPoint(-28.0f, -13.0f, -11.0f);

		bodyModel[213] = new ModelRendererTurbo(this, 285, 0, textureX, textureY); // Box 1cp
		bodyModel[213].addBox(0, 0, 0, 77, 2, 1, 0f);
		bodyModel[213].setRotationPoint(-17.0f, -13.0f, -11.0f);

		bodyModel[214] = new ModelRendererTurbo(this, 467, 123, textureX, textureY); // Box 81cp
		bodyModel[214].addBox(0, 0, 0, 0, 1, 15, 0f);
		bodyModel[214].setRotationPoint(19.0f, -23.5f, -7.5f);

		bodyModel[215] = new ModelRendererTurbo(this, 451, 113, textureX, textureY); // Box 81cp
		bodyModel[215].addBox(0, 0, 0, 0, 1, 15, 0f);
		bodyModel[215].setRotationPoint(23.0f, -23.5f, -7.5f);

		bodyModel[216] = new ModelRendererTurbo(this, 420, 113, textureX, textureY); // Box 81cp
		bodyModel[216].addBox(0, 0, 0, 0, 1, 15, 0f);
		bodyModel[216].setRotationPoint(27.0f, -23.5f, -7.5f);

		bodyModel[217] = new ModelRendererTurbo(this, 389, 113, textureX, textureY); // Box 81cp
		bodyModel[217].addBox(0, 0, 0, 0, 1, 15, 0f);
		bodyModel[217].setRotationPoint(31.0f, -23.5f, -7.5f);

		bodyModel[218] = new ModelRendererTurbo(this, 337, 113, textureX, textureY); // Box 81cp
		bodyModel[218].addBox(0, 0, 0, 0, 1, 15, 0f);
		bodyModel[218].setRotationPoint(35.0f, -23.5f, -7.5f);

		bodyModel[219] = new ModelRendererTurbo(this, 306, 113, textureX, textureY); // Box 81cp
		bodyModel[219].addBox(0, 0, 0, 0, 1, 15, 0f);
		bodyModel[219].setRotationPoint(39.0f, -23.5f, -7.5f);

		bodyModel[220] = new ModelRendererTurbo(this, 460, 67, textureX, textureY); // Box 1cp
		bodyModel[220].addBox(0, 0, 0, 4, 5, 0, 0f);
		bodyModel[220].setRotationPoint(60.0f, 0.0f, -11.0f);

		bodyModel[221] = new ModelRendererTurbo(this, 389, 62, textureX, textureY); // Box 1cp
		bodyModel[221].addBox(0, 0, 0, 4, 5, 0, 0f);
		bodyModel[221].setRotationPoint(-57.0f, 0.0f, -11.0f);

		bodyModel[222] = new ModelRendererTurbo(this, 502, 51, textureX, textureY); // Box 1cp
		bodyModel[222].addBox(0, 0, 0, 4, 5, 0, 0f);
		bodyModel[222].setRotationPoint(-57.0f, 0.0f, 11.0f);

		bodyModel[223] = new ModelRendererTurbo(this, 483, 0, textureX, textureY); // Box 1cp
		bodyModel[223].addBox(0, 0, 0, 4, 5, 0, 0f);
		bodyModel[223].setRotationPoint(60.0f, 0.0f, 11.0f);

		bodyModel[224] = new ModelRendererTurbo(this, 390, 37, textureX, textureY); // Back Right Headlamp Socket
		bodyModel[224].flip = true;
		bodyModel[224].addCylinder(0, 0, 0, 1, 2, 8, 1.7f, 1.7f, 3);
		bodyModel[224].setRotationPoint(-65.1f, -4.0f, -8.0f);

		bodyModel[225] = new ModelRendererTurbo(this, 12, 33, textureX, textureY); // Back Left Headamp Socket
		bodyModel[225].flip = true;
		bodyModel[225].addCylinder(0, 0, 0, 1, 2, 8, 1.7f, 1.7f, 3);
		bodyModel[225].setRotationPoint(-65.1f, -4.0f, 8.0f);

		bodyModel[226] = new ModelRendererTurbo(this, 0, 33, textureX, textureY); // Back Top Headlamp Socket
		bodyModel[226].flip = true;
		bodyModel[226].addCylinder(0, 0, 0, 1, 2, 8, 1.7f, 1.7f, 3);
		bodyModel[226].setRotationPoint(-65.6f, -22.0f, 0.0f);

		bodyModel[227] = new ModelRendererTurbo(this, 12, 25, textureX, textureY); // Front Left Headlamp Socket
		bodyModel[227].flip = true;
		bodyModel[227].addCylinder(0, 0, 0, 1, 2, 8, 1.7f, 1.7f, 3);
		bodyModel[227].setRotationPoint(70.1f, -4.0f, -8.0f);

		bodyModel[228] = new ModelRendererTurbo(this, 0, 25, textureX, textureY); // Front Right Headlamp Socket
		bodyModel[228].flip = true;
		bodyModel[228].addCylinder(0, 0, 0, 1, 2, 8, 1.7f, 1.7f, 3);
		bodyModel[228].setRotationPoint(70.1f, -4.0f, 8.0f);

		bodyModel[229] = new ModelRendererTurbo(this, 507, 12, textureX, textureY); // Front Top Headlamp Socket
		bodyModel[229].flip = true;
		bodyModel[229].addCylinder(0, 0, 0, 1, 2, 8, 1.7f, 1.7f, 3);
		bodyModel[229].setRotationPoint(70.6f, -22.0f, 0.0f);

		bodyModel[230] = new ModelRendererTurbo(this, 390, 8, textureX, textureY); // Front Right Taillamp Socket
		bodyModel[230].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0);
		bodyModel[230].setRotationPoint(-65.2f, -3.5f, -8.75f);

		bodyModel[231] = new ModelRendererTurbo(this, 338, 8, textureX, textureY); // Front Left Taillamp Socket
		bodyModel[231].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0);
		bodyModel[231].setRotationPoint(-65.2f, -3.5f, 7.25f);

		bodyModel[232] = new ModelRendererTurbo(this, 292, 8, textureX, textureY); // Front Right Taillamp Socket
		bodyModel[232].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0);
		bodyModel[232].setRotationPoint(71.2f, -3.5f, 7.25f);

		bodyModel[233] = new ModelRendererTurbo(this, 285, 8, textureX, textureY); // Front Left Taillamp Socket
		bodyModel[233].addShapeBox(0, 0, 0, 1, 1, 1, 0, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0);
		bodyModel[233].setRotationPoint(71.2f, -3.5f, -8.75f);

		flipAll();
	}

	// ---- wozki (Model303D_Bogie) dorysowywane pod pudlem ----
	// czopy w pudle: x=43 i x=-36, srodek wozka: x=0 (16 jednostek = 1 blok)
	private static final float BOGIE_FRONT_X = 2.69F;  // przedni wozek
	private static final float BOGIE_REAR_X  = -2.25F; // tylny wozek
	private static final float BOGIE_Y = -0.0625F;  // wysokosc wozkow (gora/dol)

	private final Model303D_Bogie bogie = new Model303D_Bogie();

	@Override
	public void render(net.minecraft.entity.Entity entity, float f0, float f1, float f2, float f3, float f4, float scale) {
		super.render(entity, f0, f1, f2, f3, f4, scale); // pudlo

		tmt.Tessellator.bindTexture(new net.minecraft.util.ResourceLocation(trainaddon.common.library.Info.modID,
				"textures/trains/Locomotives/Diesel/303D_/303D_Bogie.png"));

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