//FMT-Marker DFM-1.0
//Creator: GreenPC

package trainaddon.client.render.locomotive.diseal;

import tmt.ModelConverter;
import tmt.ModelRendererTurbo;

/** This file was exported via the (Default) FlansMod Exporter of<br>
 *  FMT (Fex's Modelling Toolbox) v.2.7.7 &copy; 2026 - Fexcraft.net<br>
 *  All rights reserved. For this Model's License contact the Author/Creator.
 */
public class Model6D_Bogie extends ModelConverter {

	private int textureX = 512;
	private int textureY = 512;

	public Model6D_Bogie(){
		bodyModel = new ModelRendererTurbo[124];
		//
		bodyModel[0] = new ModelRendererTurbo(this, 1, 1, textureX, textureY);
		bodyModel[0].addBox(0, 0, 0, 8, 8, 0, 0f);
		bodyModel[0].setRotationPoint(-12.5f, 1.0f, -5.01f);

		bodyModel[1] = new ModelRendererTurbo(this, 9, 1, textureX, textureY);
		bodyModel[1].addBox(0, 0, 0, 27, 4, 10, 0f);
		bodyModel[1].setRotationPoint(-13.5f, 2.0f, -5.0f);

		bodyModel[2] = new ModelRendererTurbo(this, 81, 1, textureX, textureY);
		bodyModel[2].addBox(0, 0, 0, 8, 8, 0, 0f);
		bodyModel[2].setRotationPoint(4.5f, 1.0f, -5.01f);

		bodyModel[3] = new ModelRendererTurbo(this, 105, 1, textureX, textureY);
		bodyModel[3].addBox(0, 0, 0, 8, 8, 0, 0f);
		bodyModel[3].setRotationPoint(-12.5f, 1.0f, 5.01f);

		bodyModel[4] = new ModelRendererTurbo(this, 129, 1, textureX, textureY);
		bodyModel[4].addBox(0, 0, 0, 8, 8, 0, 0f);
		bodyModel[4].setRotationPoint(4.5f, 1.0f, 5.01f);

		bodyModel[5] = new ModelRendererTurbo(this, 153, 1, textureX, textureY);
		bodyModel[5].addBox(0, 0, 0, 13, 2, 2, 0f);
		bodyModel[5].setRotationPoint(-6.5f, 2.0f, -7.0f);

		bodyModel[6] = new ModelRendererTurbo(this, 185, 1, textureX, textureY);
		bodyModel[6].addShapeBox(0, 0, 0, 4, 2, 2, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[6].setRotationPoint(-10.5f, 2.0f, -7.0f);

		bodyModel[7] = new ModelRendererTurbo(this, 201, 1, textureX, textureY);
		bodyModel[7].addShapeBox(0, 0, 0, 4, 2, 2, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[7].setRotationPoint(6.5f, 2.0f, -7.0f);

		bodyModel[8] = new ModelRendererTurbo(this, 217, 1, textureX, textureY);
		bodyModel[8].addShapeBox(0, 0, 0, 1, 3, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0, 0, 0.5f, 0, 0, 0.5f, 0, 0, 0.5f, 0);
		bodyModel[8].setRotationPoint(-9.0f, 4.5f, -6.5f);

		bodyModel[9] = new ModelRendererTurbo(this, 225, 1, textureX, textureY);
		bodyModel[9].addShapeBox(0, 0, 0, 3, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.75f, 0, 0, -0.75f, 0, 0, 0, 0);
		bodyModel[9].setRotationPoint(-8.0f, 7.0f, -6.5f);

		bodyModel[10] = new ModelRendererTurbo(this, 241, 1, textureX, textureY);
		bodyModel[10].addShapeBox(0, 0, 0, 3, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.75f, 0, 0, 0, 0, 0, 0, 0, 0, -0.75f, 0);
		bodyModel[10].setRotationPoint(-12.0f, 7.0f, -6.5f);

		bodyModel[11] = new ModelRendererTurbo(this, 257, 1, textureX, textureY);
		bodyModel[11].addBox(0, 0, 0, 1, 3, 1, 0f);
		bodyModel[11].setRotationPoint(-12.0f, 4.0f, -6.5f);

		bodyModel[12] = new ModelRendererTurbo(this, 265, 1, textureX, textureY);
		bodyModel[12].addBox(0, 0, 0, 1, 3, 1, 0f);
		bodyModel[12].setRotationPoint(-6.0f, 4.0f, -6.5f);

		bodyModel[13] = new ModelRendererTurbo(this, 273, 1, textureX, textureY);
		bodyModel[13].addShapeBox(0, 0, 0, 3, 2, 2, 0, 0, -1, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[13].setRotationPoint(10.5f, 2.0f, -7.0f);

		bodyModel[14] = new ModelRendererTurbo(this, 289, 1, textureX, textureY);
		bodyModel[14].addShapeBox(0, 0, 0, 3, 2, 2, 0, 0, -0.5f, 0, 0, -1, 0, 0, -1, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[14].setRotationPoint(-13.5f, 2.0f, -7.0f);

		bodyModel[15] = new ModelRendererTurbo(this, 305, 1, textureX, textureY);
		bodyModel[15].addShapeBox(0, 0, 0, 3, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.75f, 0, 0, -0.75f, 0, 0, 0, 0);
		bodyModel[15].setRotationPoint(9.0f, 7.0f, -6.5f);

		bodyModel[16] = new ModelRendererTurbo(this, 321, 1, textureX, textureY);
		bodyModel[16].addShapeBox(0, 0, 0, 3, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.75f, 0, 0, 0, 0, 0, 0, 0, 0, -0.75f, 0);
		bodyModel[16].setRotationPoint(5.0f, 7.0f, -6.5f);

		bodyModel[17] = new ModelRendererTurbo(this, 337, 1, textureX, textureY);
		bodyModel[17].addBox(0, 0, 0, 1, 3, 1, 0f);
		bodyModel[17].setRotationPoint(5.0f, 4.0f, -6.5f);

		bodyModel[18] = new ModelRendererTurbo(this, 345, 1, textureX, textureY);
		bodyModel[18].addBox(0, 0, 0, 1, 3, 1, 0f);
		bodyModel[18].setRotationPoint(11.0f, 4.0f, -6.5f);

		bodyModel[19] = new ModelRendererTurbo(this, 353, 1, textureX, textureY);
		bodyModel[19].addShapeBox(0, 0, 0, 3, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[19].setRotationPoint(-10.0f, 5.5f, -8.0f);

		bodyModel[20] = new ModelRendererTurbo(this, 369, 1, textureX, textureY);
		bodyModel[20].addShapeBox(0, 0, 0, 3, 1, 2, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[20].setRotationPoint(-10.0f, 4.5f, 6.0f);

		bodyModel[21] = new ModelRendererTurbo(this, 385, 1, textureX, textureY);
		bodyModel[21].addShapeBox(0, 0, 0, 3, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[21].setRotationPoint(7.0f, 5.5f, -8.0f);

		bodyModel[22] = new ModelRendererTurbo(this, 401, 1, textureX, textureY);
		bodyModel[22].addShapeBox(0, 0, 0, 3, 1, 2, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[22].setRotationPoint(7.0f, 4.5f, 6.0f);

		bodyModel[23] = new ModelRendererTurbo(this, 417, 1, textureX, textureY);
		bodyModel[23].addShapeBox(0, 0, 0, 1, 3, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0, 0, 0.5f, 0, 0, 0.5f, 0, 0, 0.5f, 0);
		bodyModel[23].setRotationPoint(8.0f, 4.5f, -6.5f);

		bodyModel[24] = new ModelRendererTurbo(this, 89, 1, textureX, textureY);
		bodyModel[24].addBox(0, 0, 0, 1, 1, 11, 0f);
		bodyModel[24].setRotationPoint(-9.0f, 4.5f, -5.5f);

		bodyModel[25] = new ModelRendererTurbo(this, 137, 1, textureX, textureY);
		bodyModel[25].addBox(0, 0, 0, 1, 1, 11, 0f);
		bodyModel[25].setRotationPoint(8.0f, 4.5f, -5.5f);

		bodyModel[26] = new ModelRendererTurbo(this, 425, 1, textureX, textureY);
		bodyModel[26].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[26].setRotationPoint(-12.5f, 6.5f, -7.0f);

		bodyModel[27] = new ModelRendererTurbo(this, 441, 1, textureX, textureY);
		bodyModel[27].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[27].setRotationPoint(-12.5f, 5.75f, -7.0f);

		bodyModel[28] = new ModelRendererTurbo(this, 457, 1, textureX, textureY);
		bodyModel[28].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[28].setRotationPoint(-12.5f, 5.2f, -7.0f);

		bodyModel[29] = new ModelRendererTurbo(this, 473, 1, textureX, textureY);
		bodyModel[29].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[29].setRotationPoint(-12.5f, 4.65f, -7.0f);

		bodyModel[30] = new ModelRendererTurbo(this, 489, 1, textureX, textureY);
		bodyModel[30].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[30].setRotationPoint(-12.5f, 4.1f, -7.0f);

		bodyModel[31] = new ModelRendererTurbo(this, 121, 9, textureX, textureY);
		bodyModel[31].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[31].setRotationPoint(-12.5f, 3.6f, -7.0f);

		bodyModel[32] = new ModelRendererTurbo(this, 169, 9, textureX, textureY);
		bodyModel[32].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[32].setRotationPoint(-6.5f, 6.5f, -7.0f);

		bodyModel[33] = new ModelRendererTurbo(this, 185, 9, textureX, textureY);
		bodyModel[33].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[33].setRotationPoint(-6.5f, 5.75f, -7.0f);

		bodyModel[34] = new ModelRendererTurbo(this, 201, 9, textureX, textureY);
		bodyModel[34].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[34].setRotationPoint(-6.5f, 5.2f, -7.0f);

		bodyModel[35] = new ModelRendererTurbo(this, 217, 9, textureX, textureY);
		bodyModel[35].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[35].setRotationPoint(-6.5f, 4.65f, -7.0f);

		bodyModel[36] = new ModelRendererTurbo(this, 233, 9, textureX, textureY);
		bodyModel[36].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[36].setRotationPoint(-6.5f, 4.1f, -7.0f);

		bodyModel[37] = new ModelRendererTurbo(this, 249, 9, textureX, textureY);
		bodyModel[37].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[37].setRotationPoint(-6.5f, 3.6f, -7.0f);

		bodyModel[38] = new ModelRendererTurbo(this, 265, 9, textureX, textureY);
		bodyModel[38].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[38].setRotationPoint(4.5f, 6.5f, -7.0f);

		bodyModel[39] = new ModelRendererTurbo(this, 281, 9, textureX, textureY);
		bodyModel[39].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[39].setRotationPoint(4.5f, 5.75f, -7.0f);

		bodyModel[40] = new ModelRendererTurbo(this, 297, 9, textureX, textureY);
		bodyModel[40].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[40].setRotationPoint(4.5f, 5.2f, -7.0f);

		bodyModel[41] = new ModelRendererTurbo(this, 313, 9, textureX, textureY);
		bodyModel[41].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[41].setRotationPoint(4.5f, 4.65f, -7.0f);

		bodyModel[42] = new ModelRendererTurbo(this, 329, 9, textureX, textureY);
		bodyModel[42].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[42].setRotationPoint(4.5f, 4.1f, -7.0f);

		bodyModel[43] = new ModelRendererTurbo(this, 345, 9, textureX, textureY);
		bodyModel[43].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[43].setRotationPoint(4.5f, 3.6f, -7.0f);

		bodyModel[44] = new ModelRendererTurbo(this, 361, 9, textureX, textureY);
		bodyModel[44].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[44].setRotationPoint(10.5f, 6.5f, -7.0f);

		bodyModel[45] = new ModelRendererTurbo(this, 377, 9, textureX, textureY);
		bodyModel[45].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[45].setRotationPoint(10.5f, 5.75f, -7.0f);

		bodyModel[46] = new ModelRendererTurbo(this, 393, 9, textureX, textureY);
		bodyModel[46].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[46].setRotationPoint(10.5f, 5.2f, -7.0f);

		bodyModel[47] = new ModelRendererTurbo(this, 409, 9, textureX, textureY);
		bodyModel[47].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[47].setRotationPoint(10.5f, 4.65f, -7.0f);

		bodyModel[48] = new ModelRendererTurbo(this, 425, 9, textureX, textureY);
		bodyModel[48].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[48].setRotationPoint(10.5f, 4.1f, -7.0f);

		bodyModel[49] = new ModelRendererTurbo(this, 441, 9, textureX, textureY);
		bodyModel[49].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[49].setRotationPoint(10.5f, 3.6f, -7.0f);

		bodyModel[50] = new ModelRendererTurbo(this, 441, 9, textureX, textureY);
		bodyModel[50].addBox(0, 0, 0, 2, 1, 14, 0f);
		bodyModel[50].setRotationPoint(-1.0f, 6.0f, -7.0f);

		bodyModel[51] = new ModelRendererTurbo(this, 465, 9, textureX, textureY);
		bodyModel[51].addBox(0, 0, 0, 6, 1, 2, 0f);
		bodyModel[51].setRotationPoint(-3.0f, 6.0f, -9.0f);

		bodyModel[52] = new ModelRendererTurbo(this, 505, 1, textureX, textureY);
		bodyModel[52].addBox(0, 0, 0, 1, 3, 1, 0f);
		bodyModel[52].setRotationPoint(-2.5f, 2.75f, -8.5f);

		bodyModel[53] = new ModelRendererTurbo(this, 489, 9, textureX, textureY);
		bodyModel[53].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[53].setRotationPoint(-3.0f, 4.5f, -9.0f);

		bodyModel[54] = new ModelRendererTurbo(this, 1, 17, textureX, textureY);
		bodyModel[54].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[54].setRotationPoint(-3.0f, 3.95f, -9.0f);

		bodyModel[55] = new ModelRendererTurbo(this, 17, 17, textureX, textureY);
		bodyModel[55].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[55].setRotationPoint(-3.0f, 3.4f, -9.0f);

		bodyModel[56] = new ModelRendererTurbo(this, 33, 17, textureX, textureY);
		bodyModel[56].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[56].setRotationPoint(-3.0f, 2.85f, -9.0f);

		bodyModel[57] = new ModelRendererTurbo(this, 49, 17, textureX, textureY);
		bodyModel[57].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f);
		bodyModel[57].setRotationPoint(-3.0f, 1.85f, -9.0f);

		bodyModel[58] = new ModelRendererTurbo(this, 505, 9, textureX, textureY);
		bodyModel[58].addBox(0, 0, 0, 1, 3, 1, 0f);
		bodyModel[58].setRotationPoint(1.5f, 2.75f, -8.5f);

		bodyModel[59] = new ModelRendererTurbo(this, 65, 17, textureX, textureY);
		bodyModel[59].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[59].setRotationPoint(1.0f, 4.5f, -9.0f);

		bodyModel[60] = new ModelRendererTurbo(this, 81, 17, textureX, textureY);
		bodyModel[60].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[60].setRotationPoint(1.0f, 3.95f, -9.0f);

		bodyModel[61] = new ModelRendererTurbo(this, 97, 17, textureX, textureY);
		bodyModel[61].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[61].setRotationPoint(1.0f, 3.4f, -9.0f);

		bodyModel[62] = new ModelRendererTurbo(this, 113, 17, textureX, textureY);
		bodyModel[62].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[62].setRotationPoint(1.0f, 2.85f, -9.0f);

		bodyModel[63] = new ModelRendererTurbo(this, 129, 17, textureX, textureY);
		bodyModel[63].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f);
		bodyModel[63].setRotationPoint(1.0f, 1.85f, -9.0f);

		bodyModel[64] = new ModelRendererTurbo(this, 145, 17, textureX, textureY);
		bodyModel[64].addBox(0, 0, 0, 6, 1, 2, 0f);
		bodyModel[64].setRotationPoint(-3.0f, 6.0f, 7.0f);

		bodyModel[65] = new ModelRendererTurbo(this, 169, 17, textureX, textureY);
		bodyModel[65].addBox(0, 0, 0, 1, 3, 1, 0f);
		bodyModel[65].setRotationPoint(-2.5f, 2.75f, 7.5f);

		bodyModel[66] = new ModelRendererTurbo(this, 177, 17, textureX, textureY);
		bodyModel[66].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[66].setRotationPoint(-3.0f, 4.5f, 7.0f);

		bodyModel[67] = new ModelRendererTurbo(this, 193, 17, textureX, textureY);
		bodyModel[67].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[67].setRotationPoint(-3.0f, 3.95f, 7.0f);

		bodyModel[68] = new ModelRendererTurbo(this, 209, 17, textureX, textureY);
		bodyModel[68].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[68].setRotationPoint(-3.0f, 3.4f, 7.0f);

		bodyModel[69] = new ModelRendererTurbo(this, 225, 17, textureX, textureY);
		bodyModel[69].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[69].setRotationPoint(-3.0f, 2.85f, 7.0f);

		bodyModel[70] = new ModelRendererTurbo(this, 241, 17, textureX, textureY);
		bodyModel[70].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f);
		bodyModel[70].setRotationPoint(-3.0f, 1.85f, 7.0f);

		bodyModel[71] = new ModelRendererTurbo(this, 257, 17, textureX, textureY);
		bodyModel[71].addBox(0, 0, 0, 1, 3, 1, 0f);
		bodyModel[71].setRotationPoint(1.5f, 2.75f, 7.5f);

		bodyModel[72] = new ModelRendererTurbo(this, 265, 17, textureX, textureY);
		bodyModel[72].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f);
		bodyModel[72].setRotationPoint(1.0f, 5.25f, 7.0f);

		bodyModel[73] = new ModelRendererTurbo(this, 281, 17, textureX, textureY);
		bodyModel[73].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[73].setRotationPoint(1.0f, 4.5f, 7.0f);

		bodyModel[74] = new ModelRendererTurbo(this, 297, 17, textureX, textureY);
		bodyModel[74].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[74].setRotationPoint(1.0f, 3.95f, 7.0f);

		bodyModel[75] = new ModelRendererTurbo(this, 313, 17, textureX, textureY);
		bodyModel[75].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[75].setRotationPoint(1.0f, 3.4f, 7.0f);

		bodyModel[76] = new ModelRendererTurbo(this, 329, 17, textureX, textureY);
		bodyModel[76].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[76].setRotationPoint(1.0f, 2.85f, 7.0f);

		bodyModel[77] = new ModelRendererTurbo(this, 345, 17, textureX, textureY);
		bodyModel[77].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f);
		bodyModel[77].setRotationPoint(1.0f, 1.85f, 7.0f);

		bodyModel[78] = new ModelRendererTurbo(this, 361, 17, textureX, textureY);
		bodyModel[78].addBox(0, 0, 0, 13, 2, 2, 0f);
		bodyModel[78].setRotationPoint(-6.5f, 2.0f, 5.0f);

		bodyModel[79] = new ModelRendererTurbo(this, 393, 17, textureX, textureY);
		bodyModel[79].addShapeBox(0, 0, 0, 4, 2, 2, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[79].setRotationPoint(-10.5f, 2.0f, 5.0f);

		bodyModel[80] = new ModelRendererTurbo(this, 409, 17, textureX, textureY);
		bodyModel[80].addShapeBox(0, 0, 0, 4, 2, 2, 0, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[80].setRotationPoint(6.5f, 2.0f, 5.0f);

		bodyModel[81] = new ModelRendererTurbo(this, 425, 17, textureX, textureY);
		bodyModel[81].addShapeBox(0, 0, 0, 3, 2, 2, 0, 0, -1, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[81].setRotationPoint(10.5f, 2.0f, 5.0f);

		bodyModel[82] = new ModelRendererTurbo(this, 441, 17, textureX, textureY);
		bodyModel[82].addShapeBox(0, 0, 0, 3, 2, 2, 0, 0, -0.5f, 0, 0, -1, 0, 0, -1, 0, 0, -0.5f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[82].setRotationPoint(-13.5f, 2.0f, 5.0f);

		bodyModel[83] = new ModelRendererTurbo(this, 465, 17, textureX, textureY);
		bodyModel[83].addShapeBox(0, 0, 0, 1, 3, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0, 0, 0.5f, 0, 0, 0.5f, 0, 0, 0.5f, 0);
		bodyModel[83].setRotationPoint(-9.0f, 4.5f, 5.5f);

		bodyModel[84] = new ModelRendererTurbo(this, 153, 9, textureX, textureY);
		bodyModel[84].addShapeBox(0, 0, 0, 3, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.75f, 0, 0, -0.75f, 0, 0, 0, 0);
		bodyModel[84].setRotationPoint(-8.0f, 7.0f, 5.5f);

		bodyModel[85] = new ModelRendererTurbo(this, 473, 17, textureX, textureY);
		bodyModel[85].addShapeBox(0, 0, 0, 3, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.75f, 0, 0, 0, 0, 0, 0, 0, 0, -0.75f, 0);
		bodyModel[85].setRotationPoint(-12.0f, 7.0f, 5.5f);

		bodyModel[86] = new ModelRendererTurbo(this, 489, 17, textureX, textureY);
		bodyModel[86].addBox(0, 0, 0, 1, 3, 1, 0f);
		bodyModel[86].setRotationPoint(-12.0f, 4.0f, 5.5f);

		bodyModel[87] = new ModelRendererTurbo(this, 497, 17, textureX, textureY);
		bodyModel[87].addBox(0, 0, 0, 1, 3, 1, 0f);
		bodyModel[87].setRotationPoint(-6.0f, 4.0f, 5.5f);

		bodyModel[88] = new ModelRendererTurbo(this, 1, 25, textureX, textureY);
		bodyModel[88].addShapeBox(0, 0, 0, 3, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.75f, 0, 0, -0.75f, 0, 0, 0, 0);
		bodyModel[88].setRotationPoint(9.0f, 7.0f, 5.5f);

		bodyModel[89] = new ModelRendererTurbo(this, 17, 25, textureX, textureY);
		bodyModel[89].addShapeBox(0, 0, 0, 3, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.75f, 0, 0, 0, 0, 0, 0, 0, 0, -0.75f, 0);
		bodyModel[89].setRotationPoint(5.0f, 7.0f, 5.5f);

		bodyModel[90] = new ModelRendererTurbo(this, 505, 17, textureX, textureY);
		bodyModel[90].addBox(0, 0, 0, 1, 3, 1, 0f);
		bodyModel[90].setRotationPoint(5.0f, 4.0f, 5.5f);

		bodyModel[91] = new ModelRendererTurbo(this, 33, 25, textureX, textureY);
		bodyModel[91].addBox(0, 0, 0, 1, 3, 1, 0f);
		bodyModel[91].setRotationPoint(11.0f, 4.0f, 5.5f);

		bodyModel[92] = new ModelRendererTurbo(this, 41, 25, textureX, textureY);
		bodyModel[92].addShapeBox(0, 0, 0, 1, 3, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.5f, 0, 0, 0.5f, 0, 0, 0.5f, 0, 0, 0.5f, 0);
		bodyModel[92].setRotationPoint(8.0f, 4.5f, 5.5f);

		bodyModel[93] = new ModelRendererTurbo(this, 49, 25, textureX, textureY);
		bodyModel[93].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[93].setRotationPoint(-12.5f, 6.5f, 5.0f);

		bodyModel[94] = new ModelRendererTurbo(this, 65, 25, textureX, textureY);
		bodyModel[94].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[94].setRotationPoint(-12.5f, 5.75f, 5.0f);

		bodyModel[95] = new ModelRendererTurbo(this, 81, 25, textureX, textureY);
		bodyModel[95].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[95].setRotationPoint(-12.5f, 5.2f, 5.0f);

		bodyModel[96] = new ModelRendererTurbo(this, 97, 25, textureX, textureY);
		bodyModel[96].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[96].setRotationPoint(-12.5f, 4.65f, 5.0f);

		bodyModel[97] = new ModelRendererTurbo(this, 113, 25, textureX, textureY);
		bodyModel[97].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[97].setRotationPoint(-12.5f, 4.1f, 5.0f);

		bodyModel[98] = new ModelRendererTurbo(this, 129, 25, textureX, textureY);
		bodyModel[98].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[98].setRotationPoint(-12.5f, 3.6f, 5.0f);

		bodyModel[99] = new ModelRendererTurbo(this, 145, 25, textureX, textureY);
		bodyModel[99].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[99].setRotationPoint(-6.5f, 6.5f, 5.0f);

		bodyModel[100] = new ModelRendererTurbo(this, 161, 25, textureX, textureY);
		bodyModel[100].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[100].setRotationPoint(-6.5f, 5.75f, 5.0f);

		bodyModel[101] = new ModelRendererTurbo(this, 177, 25, textureX, textureY);
		bodyModel[101].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[101].setRotationPoint(-6.5f, 5.2f, 5.0f);

		bodyModel[102] = new ModelRendererTurbo(this, 193, 25, textureX, textureY);
		bodyModel[102].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[102].setRotationPoint(-6.5f, 4.65f, 5.0f);

		bodyModel[103] = new ModelRendererTurbo(this, 209, 25, textureX, textureY);
		bodyModel[103].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[103].setRotationPoint(-6.5f, 4.1f, 5.0f);

		bodyModel[104] = new ModelRendererTurbo(this, 225, 25, textureX, textureY);
		bodyModel[104].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[104].setRotationPoint(-6.5f, 3.6f, 5.0f);

		bodyModel[105] = new ModelRendererTurbo(this, 241, 25, textureX, textureY);
		bodyModel[105].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[105].setRotationPoint(4.5f, 6.5f, 5.0f);

		bodyModel[106] = new ModelRendererTurbo(this, 257, 25, textureX, textureY);
		bodyModel[106].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[106].setRotationPoint(4.5f, 5.75f, 5.0f);

		bodyModel[107] = new ModelRendererTurbo(this, 273, 25, textureX, textureY);
		bodyModel[107].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[107].setRotationPoint(4.5f, 5.2f, 5.0f);

		bodyModel[108] = new ModelRendererTurbo(this, 289, 25, textureX, textureY);
		bodyModel[108].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[108].setRotationPoint(4.5f, 4.65f, 5.0f);

		bodyModel[109] = new ModelRendererTurbo(this, 305, 25, textureX, textureY);
		bodyModel[109].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[109].setRotationPoint(4.5f, 4.1f, 5.0f);

		bodyModel[110] = new ModelRendererTurbo(this, 321, 25, textureX, textureY);
		bodyModel[110].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[110].setRotationPoint(4.5f, 3.6f, 5.0f);

		bodyModel[111] = new ModelRendererTurbo(this, 337, 25, textureX, textureY);
		bodyModel[111].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[111].setRotationPoint(10.5f, 6.5f, 5.0f);

		bodyModel[112] = new ModelRendererTurbo(this, 353, 25, textureX, textureY);
		bodyModel[112].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[112].setRotationPoint(10.5f, 5.75f, 5.0f);

		bodyModel[113] = new ModelRendererTurbo(this, 369, 25, textureX, textureY);
		bodyModel[113].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[113].setRotationPoint(10.5f, 5.2f, 5.0f);

		bodyModel[114] = new ModelRendererTurbo(this, 385, 25, textureX, textureY);
		bodyModel[114].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[114].setRotationPoint(10.5f, 4.65f, 5.0f);

		bodyModel[115] = new ModelRendererTurbo(this, 401, 25, textureX, textureY);
		bodyModel[115].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[115].setRotationPoint(10.5f, 4.1f, 5.0f);

		bodyModel[116] = new ModelRendererTurbo(this, 417, 25, textureX, textureY);
		bodyModel[116].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f, -0.125f, -0.5f, -0.125f);
		bodyModel[116].setRotationPoint(10.5f, 3.6f, 5.0f);

		bodyModel[117] = new ModelRendererTurbo(this, 433, 25, textureX, textureY);
		bodyModel[117].addShapeBox(0, 0, 0, 3, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[117].setRotationPoint(-10.0f, 5.5f, 6.0f);

		bodyModel[118] = new ModelRendererTurbo(this, 449, 25, textureX, textureY);
		bodyModel[118].addShapeBox(0, 0, 0, 3, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0, 0, -0.5f, 0);
		bodyModel[118].setRotationPoint(7.0f, 5.5f, 6.0f);

		bodyModel[119] = new ModelRendererTurbo(this, 465, 25, textureX, textureY);
		bodyModel[119].addShapeBox(0, 0, 0, 3, 1, 2, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[119].setRotationPoint(-10.0f, 4.5f, -8.0f);

		bodyModel[120] = new ModelRendererTurbo(this, 481, 25, textureX, textureY);
		bodyModel[120].addShapeBox(0, 0, 0, 3, 1, 2, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
		bodyModel[120].setRotationPoint(7.0f, 4.5f, -8.0f);

		bodyModel[121] = new ModelRendererTurbo(this, 497, 25, textureX, textureY);
		bodyModel[121].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f);
		bodyModel[121].setRotationPoint(-3.0f, 5.25f, 7.0f);

		bodyModel[122] = new ModelRendererTurbo(this, 1, 33, textureX, textureY);
		bodyModel[122].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f);
		bodyModel[122].setRotationPoint(1.0f, 5.25f, -9.0f);

		bodyModel[123] = new ModelRendererTurbo(this, 17, 33, textureX, textureY);
		bodyModel[123].addShapeBox(0, 0, 0, 2, 1, 2, 0, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, 0, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f, -0.125f, -0.25f, -0.125f);
		bodyModel[123].setRotationPoint(-3.0f, 5.25f, -9.0f);

		flipAll();
	}

}
