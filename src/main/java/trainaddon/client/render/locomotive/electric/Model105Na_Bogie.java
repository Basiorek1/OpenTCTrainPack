//FMT-Marker DFM-1.0
//Creator: Account

package trainaddon.client.render.locomotive.electric;

import tmt.ModelConverter;
import tmt.ModelRendererTurbo;

/** This file was exported via the (Default) FlansMod Exporter of<br>
 *  FMT (Fex's Modelling Toolbox) v.2.7.7 &copy; 2026 - Fexcraft.net<br>
 *  All rights reserved. For this Model's License contact the Author/Creator.
 */
public class Model105Na_Bogie extends ModelConverter {

	private int textureX = 128;
	private int textureY = 32; // tekstura 128x32

	public Model105Na_Bogie(){
		bodyModel = new ModelRendererTurbo[51];
		//
		bodyModel[0] = new ModelRendererTurbo(this, 21, 15, textureX, textureY); // Box 10
		bodyModel[0].addShapeBox(0, 0, 0, 14, 1, 1, 0, 0, 0, -0.1f, 0, 0, -0.1f, 0, 0, 0, 0, 0, 0, 0, 0, -0.1f, 0, 0, -0.1f, 0, 0, 0, 0, 0, 0);
		bodyModel[0].setRotationPoint(-7.0f, 7.5f, -6.0f);

		bodyModel[1] = new ModelRendererTurbo(this, 61, 1, textureX, textureY); // Box 12
		bodyModel[1].addShapeBox(0, 0, 0, 6, 1, 1, 0, 0, 0, -0.2f, 0, 0, -0.2f, 0, 0, -0.2f, 0, 0, -0.2f, -0.2f, 0, -0.2f, -0.2f, 0, -0.2f, -0.2f, 0, -0.2f, -0.2f, 0, -0.2f);
		bodyModel[1].setRotationPoint(-3.0f, 8.5f, -6.0f);

		bodyModel[2] = new ModelRendererTurbo(this, 73, 16, textureX, textureY); // Box 13
		bodyModel[2].addShapeBox(0, 0, 0, 1, 2, 1, 0, 0, 0.5f, 0.2f, 0, 0.5f, 0.2f, 0, 0.5f, -0.2f, 0, 0.5f, -0.2f, 0, -0.5f, 0.2f, 0, -0.5f, 0.2f, 0, -0.5f, -0.2f, 0, -0.5f, -0.2f);
		bodyModel[2].setRotationPoint(-2.0f, 6.5f, -6.0f);

		bodyModel[3] = new ModelRendererTurbo(this, 69, 16, textureX, textureY); // Box 15
		bodyModel[3].addShapeBox(0, 0, 0, 1, 2, 1, 0, 0.2f, 0.5f, -0.3f, -0.5f, 0.5f, 0.4f, 0.2f, 0.5f, -0.7f, -0.5f, 0.5f, 0, 0.2f, -0.5f, -0.3f, -0.5f, -0.5f, 0.4f, 0.2f, -0.5f, -0.7f, -0.5f, -0.5f, 0);
		bodyModel[3].setRotationPoint(-2.0f, 6.5f, -6.0f);

		bodyModel[4] = new ModelRendererTurbo(this, 61, 3, textureX, textureY); // Box 16
		bodyModel[4].addShapeBox(0, 0, 0, 6, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.8f, 0, 0, -0.8f, 0, 0, -0.8f, 0, 0, -0.8f, 0);
		bodyModel[4].setRotationPoint(-3.0f, 9.5f, -6.0f);

		bodyModel[5] = new ModelRendererTurbo(this, 65, 13, textureX, textureY); // Box 17
		bodyModel[5].addShapeBox(0, 0, 0, 1, 4, 1, 0, -0.8f, 0, 0.3f, 0.2f, 0, 0.3f, 0.2f, 0, -0.9f, -0.8f, 0, -0.9f, -0.8f, 0, 0.3f, 0.2f, 0, 0.3f, 0.2f, 0, -0.9f, -0.8f, 0, -0.9f);
		bodyModel[5].setRotationPoint(-1.0f, 4.5f, -6.0f);

		bodyModel[6] = new ModelRendererTurbo(this, 83, 5, textureX, textureY); // Box 18
		bodyModel[6].addShapeBox(0, 0, 0, 2, 2, 1, 0, 0, 0.2f, 0.1f, 0, 0.2f, 0.1f, 0, 0.2f, -0.2f, 0, 0.2f, -0.2f, 0, -0.7f, 0.1f, 0, -0.7f, 0.1f, 0, -0.7f, -0.2f, 0, -0.7f, -0.2f);
		bodyModel[6].setRotationPoint(1.0f, 6.5f, -6.0f);

		bodyModel[7] = new ModelRendererTurbo(this, 69, 9, textureX, textureY); // Box 19
		bodyModel[7].addShapeBox(0, 0, 0, 3, 1, 1, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[7].setRotationPoint(-7.0f, 6.5f, -6.0f);

		bodyModel[8] = new ModelRendererTurbo(this, 69, 11, textureX, textureY); // Box 20
		bodyModel[8].addShapeBox(0, 0, 0, 3, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0);
		bodyModel[8].setRotationPoint(-7.0f, 8.5f, -6.0f);

		bodyModel[9] = new ModelRendererTurbo(this, 61, 7, textureX, textureY); // Box 21
		bodyModel[9].addShapeBox(0, 0, 0, 3, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0);
		bodyModel[9].setRotationPoint(4.0f, 8.5f, -6.0f);

		bodyModel[10] = new ModelRendererTurbo(this, 61, 5, textureX, textureY); // Box 22
		bodyModel[10].addShapeBox(0, 0, 0, 3, 1, 1, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[10].setRotationPoint(4.0f, 6.5f, -6.0f);

		bodyModel[11] = new ModelRendererTurbo(this, 1, 18, textureX, textureY); // Box 23
		bodyModel[11].addBox(0, 0, 0, 1, 1, 10, 0f);
		bodyModel[11].setRotationPoint(-6.0f, 7.5f, -5.0f);

		bodyModel[12] = new ModelRendererTurbo(this, 23, 18, textureX, textureY); // Box 24
		bodyModel[12].addBox(0, 0, 0, 1, 1, 10, 0f);
		bodyModel[12].setRotationPoint(5.0f, 7.5f, -5.0f);

		bodyModel[13] = new ModelRendererTurbo(this, 37, 1, textureX, textureY); // Box 25
		bodyModel[13].addShapeBox(0, 0, 0, 3, 1, 3, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[13].setRotationPoint(-7.0f, 6.5f, -4.0f);

		bodyModel[14] = new ModelRendererTurbo(this, 37, 9, textureX, textureY); // Box 26
		bodyModel[14].addShapeBox(0, 0, 0, 3, 1, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0);
		bodyModel[14].setRotationPoint(-7.0f, 8.5f, -4.0f);

		bodyModel[15] = new ModelRendererTurbo(this, 37, 5, textureX, textureY); // Box 27
		bodyModel[15].addShapeBox(0, 0, 0, 3, 1, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[15].setRotationPoint(-7.0f, 7.5f, -4.0f);

		bodyModel[16] = new ModelRendererTurbo(this, 9, 13, textureX, textureY); // Box 28
		bodyModel[16].addShapeBox(0, 0, 0, 5, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[16].setRotationPoint(-4.0f, 7.5f, -3.0f);

		bodyModel[17] = new ModelRendererTurbo(this, 9, 1, textureX, textureY); // Box 29
		bodyModel[17].addShapeBox(0, 0, 0, 4, 1, 3, 0, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[17].setRotationPoint(1.0f, 6.5f, -4.0f);

		bodyModel[18] = new ModelRendererTurbo(this, 9, 9, textureX, textureY); // Box 30
		bodyModel[18].addShapeBox(0, 0, 0, 4, 1, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, -1);
		bodyModel[18].setRotationPoint(1.0f, 8.5f, -4.0f);

		bodyModel[19] = new ModelRendererTurbo(this, 9, 5, textureX, textureY); // Box 31
		bodyModel[19].addShapeBox(0, 0, 0, 4, 1, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[19].setRotationPoint(1.0f, 7.5f, -4.0f);

		bodyModel[20] = new ModelRendererTurbo(this, 9, 15, textureX, textureY); // Box 32
		bodyModel[20].addShapeBox(0, 0, 0, 5, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[20].setRotationPoint(-1.0f, 7.5f, 2.0f);

		bodyModel[21] = new ModelRendererTurbo(this, 23, 9, textureX, textureY); // Box 33
		bodyModel[21].addShapeBox(0, 0, 0, 4, 1, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, -1);
		bodyModel[21].setRotationPoint(-5.0f, 8.5f, 1.0f);

		bodyModel[22] = new ModelRendererTurbo(this, 23, 5, textureX, textureY); // Box 34
		bodyModel[22].addShapeBox(0, 0, 0, 4, 1, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[22].setRotationPoint(-5.0f, 7.5f, 1.0f);

		bodyModel[23] = new ModelRendererTurbo(this, 23, 1, textureX, textureY); // Box 35
		bodyModel[23].addShapeBox(0, 0, 0, 4, 1, 3, 0, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[23].setRotationPoint(-5.0f, 6.5f, 1.0f);

		bodyModel[24] = new ModelRendererTurbo(this, 49, 9, textureX, textureY); // Box 36
		bodyModel[24].addShapeBox(0, 0, 0, 3, 1, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0);
		bodyModel[24].setRotationPoint(4.0f, 8.5f, 1.0f);

		bodyModel[25] = new ModelRendererTurbo(this, 49, 5, textureX, textureY); // Box 37
		bodyModel[25].addShapeBox(0, 0, 0, 3, 1, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[25].setRotationPoint(4.0f, 7.5f, 1.0f);

		bodyModel[26] = new ModelRendererTurbo(this, 49, 1, textureX, textureY); // Box 38
		bodyModel[26].addShapeBox(0, 0, 0, 3, 1, 3, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[26].setRotationPoint(4.0f, 6.5f, 1.0f);

		bodyModel[27] = new ModelRendererTurbo(this, 21, 13, textureX, textureY); // Box 39
		bodyModel[27].addShapeBox(0, 0, 0, 14, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.1f, 0, 0, -0.1f, 0, 0, 0, 0, 0, 0, 0, 0, -0.1f, 0, 0, -0.1f);
		bodyModel[27].setRotationPoint(-7.0f, 7.5f, 5.0f);

		bodyModel[28] = new ModelRendererTurbo(this, 61, 11, textureX, textureY); // Box 40
		bodyModel[28].addShapeBox(0, 0, 0, 3, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0);
		bodyModel[28].setRotationPoint(-7.0f, 8.5f, 5.0f);

		bodyModel[29] = new ModelRendererTurbo(this, 61, 9, textureX, textureY); // Box 41
		bodyModel[29].addShapeBox(0, 0, 0, 3, 1, 1, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[29].setRotationPoint(-7.0f, 6.5f, 5.0f);

		bodyModel[30] = new ModelRendererTurbo(this, 73, 13, textureX, textureY); // Box 42
		bodyModel[30].addShapeBox(0, 0, 0, 1, 2, 1, 0, 0.2f, 0.5f, -0.7f, -0.5f, 0.5f, 0, 0.2f, 0.5f, -0.3f, -0.5f, 0.5f, 0.4f, 0.2f, -0.5f, -0.7f, -0.5f, -0.5f, 0, 0.2f, -0.5f, -0.3f, -0.5f, -0.5f, 0.4f);
		bodyModel[30].setRotationPoint(1.0f, 6.5f, 5.0f);

		bodyModel[31] = new ModelRendererTurbo(this, 69, 13, textureX, textureY); // Box 43
		bodyModel[31].addShapeBox(0, 0, 0, 1, 2, 1, 0, 0, 0.5f, -0.2f, 0, 0.5f, -0.2f, 0, 0.5f, 0.2f, 0, 0.5f, 0.2f, 0, -0.5f, -0.2f, 0, -0.5f, -0.2f, 0, -0.5f, 0.2f, 0, -0.5f, 0.2f);
		bodyModel[31].setRotationPoint(1.0f, 6.5f, 5.0f);

		bodyModel[32] = new ModelRendererTurbo(this, 61, 13, textureX, textureY); // Box 44
		bodyModel[32].addShapeBox(0, 0, 0, 1, 4, 1, 0, 0.2f, 0, -0.9f, -0.8f, 0, -0.9f, -0.8f, 0, 0.3f, 0.2f, 0, 0.3f, 0.2f, 0, -0.9f, -0.8f, 0, -0.9f, -0.8f, 0, 0.3f, 0.2f, 0, 0.3f);
		bodyModel[32].setRotationPoint(0.0f, 4.5f, 5.0f);

		bodyModel[33] = new ModelRendererTurbo(this, 77, 5, textureX, textureY); // Box 45
		bodyModel[33].addShapeBox(0, 0, 0, 2, 2, 1, 0, 0, 0.2f, -0.2f, 0, 0.2f, -0.2f, 0, 0.2f, 0.1f, 0, 0.2f, 0.1f, 0, -0.7f, -0.2f, 0, -0.7f, -0.2f, 0, -0.7f, 0.1f, 0, -0.7f, 0.1f);
		bodyModel[33].setRotationPoint(-3.0f, 6.5f, 5.0f);

		bodyModel[34] = new ModelRendererTurbo(this, 75, 3, textureX, textureY); // Box 46
		bodyModel[34].addShapeBox(0, 0, 0, 6, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.8f, 0, 0, -0.8f, 0, 0, -0.8f, 0, 0, -0.8f, 0);
		bodyModel[34].setRotationPoint(-3.0f, 9.5f, 5.0f);

		bodyModel[35] = new ModelRendererTurbo(this, 75, 1, textureX, textureY); // Box 47
		bodyModel[35].addShapeBox(0, 0, 0, 6, 1, 1, 0, 0, 0, -0.2f, 0, 0, -0.2f, 0, 0, -0.2f, 0, 0, -0.2f, -0.2f, 0, -0.2f, -0.2f, 0, -0.2f, -0.2f, 0, -0.2f, -0.2f, 0, -0.2f);
		bodyModel[35].setRotationPoint(-3.0f, 8.5f, 5.0f);

		bodyModel[36] = new ModelRendererTurbo(this, 69, 7, textureX, textureY); // Box 48
		bodyModel[36].addShapeBox(0, 0, 0, 3, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0);
		bodyModel[36].setRotationPoint(4.0f, 8.5f, 5.0f);

		bodyModel[37] = new ModelRendererTurbo(this, 69, 5, textureX, textureY); // Box 49
		bodyModel[37].addShapeBox(0, 0, 0, 3, 1, 1, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[37].setRotationPoint(4.0f, 6.5f, 5.0f);

		bodyModel[38] = new ModelRendererTurbo(this, 71, 16, textureX, textureY); // Box 50
		bodyModel[38].addShapeBox(0, 0, 0, 1, 1, 12, 0, 0.5f, 0, -0.7f, -0.5f, 0, -0.7f, -0.5f, 0, -0.7f, 0.5f, 0, -0.7f, 0.5f, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f, 0, -0.5f, 0.5f, 0, -0.5f);
		bodyModel[38].setRotationPoint(0.0f, 4.5f, -6.0f);

		bodyModel[39] = new ModelRendererTurbo(this, 97, 16, textureX, textureY); // Box 52
		bodyModel[39].addShapeBox(0, 0, 0, 1, 1, 12, 0, 0.5f, 0, -0.7f, -0.5f, 0, -0.7f, -0.5f, 0, -0.7f, 0.5f, 0, -0.7f, 0.5f, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f, 0, -0.5f, 0.5f, 0, -0.5f);
		bodyModel[39].setRotationPoint(3.0f, 4.5f, -6.0f);

		bodyModel[40] = new ModelRendererTurbo(this, 45, 16, textureX, textureY); // Box 53
		bodyModel[40].addShapeBox(0, 0, 0, 1, 1, 12, 0, 0.5f, 0, -0.7f, -0.5f, 0, -0.7f, -0.5f, 0, -0.7f, 0.5f, 0, -0.7f, 0.5f, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f, 0, -0.5f, 0.5f, 0, -0.5f);
		bodyModel[40].setRotationPoint(-3.0f, 4.5f, -6.0f);

		bodyModel[41] = new ModelRendererTurbo(this, 85, 8, textureX, textureY); // Box 54
		bodyModel[41].addShapeBox(0, 0, 0, 1, 2, 1, 0, 0.5f, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f, 0, 0, 0.5f, 0, 0, 0.5f, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f, 0, 0, 0.5f, 0, 0);
		bodyModel[41].setRotationPoint(3.0f, 5.5f, -6.0f);

		bodyModel[42] = new ModelRendererTurbo(this, 81, 8, textureX, textureY); // Box 55
		bodyModel[42].addShapeBox(0, 0, 0, 1, 2, 1, 0, 0.5f, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f, 0, 0, 0.5f, 0, 0, 0.5f, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f, 0, 0, 0.5f, 0, 0);
		bodyModel[42].setRotationPoint(0.0f, 5.5f, -6.0f);

		bodyModel[43] = new ModelRendererTurbo(this, 77, 8, textureX, textureY); // Box 56
		bodyModel[43].addShapeBox(0, 0, 0, 1, 2, 1, 0, 0.5f, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f, 0, 0, 0.5f, 0, 0, 0.5f, 0, -0.5f, -0.5f, 0, -0.5f, -0.5f, 0, 0, 0.5f, 0, 0);
		bodyModel[43].setRotationPoint(-3.0f, 5.5f, -6.0f);

		bodyModel[44] = new ModelRendererTurbo(this, 77, 11, textureX, textureY); // Box 57
		bodyModel[44].addShapeBox(0, 0, 0, 1, 2, 1, 0, 0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, -0.5f, 0.5f, 0, -0.5f, 0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, -0.5f, 0.5f, 0, -0.5f);
		bodyModel[44].setRotationPoint(-3.0f, 5.5f, 5.0f);

		bodyModel[45] = new ModelRendererTurbo(this, 81, 11, textureX, textureY); // Box 58
		bodyModel[45].addShapeBox(0, 0, 0, 1, 2, 1, 0, 0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, -0.5f, 0.5f, 0, -0.5f, 0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, -0.5f, 0.5f, 0, -0.5f);
		bodyModel[45].setRotationPoint(0.0f, 5.5f, 5.0f);

		bodyModel[46] = new ModelRendererTurbo(this, 85, 11, textureX, textureY); // Box 59
		bodyModel[46].addShapeBox(0, 0, 0, 1, 2, 1, 0, 0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, -0.5f, 0.5f, 0, -0.5f, 0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, -0.5f, 0.5f, 0, -0.5f);
		bodyModel[46].setRotationPoint(3.0f, 5.5f, 5.0f);

		bodyModel[47] = new ModelRendererTurbo(this, 96, 0, textureX, textureY); // wheel
		bodyModel[47].addShapeBox(-2, -2, 0, 16, 16, 0, 0, 0, 0, 0, -12, 0, 0, -12, 0, 0, 0, 0, 0, 0, -12, 0, -12, -12, 0, -12, -12, 0, 0, -12, 0);
		bodyModel[47].setRotationPoint(5.5f, 8.0f, 6.01f);

		bodyModel[48] = new ModelRendererTurbo(this, 96, 0, textureX, textureY); // wheel
		bodyModel[48].addShapeBox(-2, -2, 0, 16, 16, 0, 0, 0, 0, 0, -12, 0, 0, -12, 0, 0, 0, 0, 0, 0, -12, 0, -12, -12, 0, -12, -12, 0, 0, -12, 0);
		bodyModel[48].setRotationPoint(5.5f, 8.0f, -6.01f);

		bodyModel[49] = new ModelRendererTurbo(this, 96, 0, textureX, textureY); // wheel
		bodyModel[49].addShapeBox(-2, -2, 0, 16, 16, 0, 0, 0, 0, 0, -12, 0, 0, -12, 0, 0, 0, 0, 0, 0, -12, 0, -12, -12, 0, -12, -12, 0, 0, -12, 0);
		bodyModel[49].setRotationPoint(-5.5f, 8.0f, 6.01f);

		bodyModel[50] = new ModelRendererTurbo(this, 96, 0, textureX, textureY); // wheel
		bodyModel[50].addShapeBox(-2, -2, 0, 16, 16, 0, 0, 0, 0, 0, -12, 0, 0, -12, 0, 0, 0, 0, 0, 0, -12, 0, -12, -12, 0, -12, -12, 0, 0, -12, 0);
		bodyModel[50].setRotationPoint(-5.5f, 8.0f, -6.01f);

		flipAll();
	}

}
