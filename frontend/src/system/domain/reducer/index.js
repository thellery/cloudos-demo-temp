import { produce } from "immer";
import { initHandlers } from "./initHandlers";
import { prefHandlers } from "./prefHandlers";
import { teamHandlers } from "./teamHandlers";
// import { accountHandlers } from "./accountHandlers";

const handlers = {
	...teamHandlers,
	...initHandlers,
	...prefHandlers,
	// ...accountHandlers
};

export function systemReducer ( state, action )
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
