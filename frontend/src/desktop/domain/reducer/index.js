import { produce } from "immer";
import { initHandlers } from "./initHandlers";
import { folderHandlers } from "./folderHandlers";
import { appHandlers } from "./appHandlers";
import { dndHandlers } from "./dndHandlers";
import { uiHandlers } from "./uiHandlers";

const handlers = {
	...initHandlers,
	...folderHandlers,
	...appHandlers,
	...dndHandlers,
	...uiHandlers
};

export function desktopReducer ( state, action )
{
	return produce( state, ( draft ) =>
	{
		const handler = handlers[action.type];
		if ( handler )
		{
			handler( draft, action );
		}
	} );
}
