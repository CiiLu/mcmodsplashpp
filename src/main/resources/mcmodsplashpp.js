var ASMAPI = Java.type('net.minecraftforge.coremod.api.ASMAPI');
var Opcodes = Java.type('org.objectweb.asm.Opcodes');
var InsnNode = Java.type('org.objectweb.asm.tree.InsnNode');

function initializeCoreMod() {
    return {
        'SplashManagerRedirect': {
            'target': {
                'type': 'METHOD',
                'class': 'net.minecraft.client.resources.SplashManager',
                'methodName': 'm_280369_',
                'methodDesc': '()Lnet/minecraft/client/gui/components/SplashRenderer;'
            },
            'transformer': function(methodNode) {
                ASMAPI.log('DEBUG', methodNode.caller);
                ASMAPI.log('DEBUG', "88888888");
                methodNode.instructions.clear();
                var methodInsn = ASMAPI.buildMethodCall(
                    'io/github/ciilu/mcmodsplashpp/Mcmodsplashpp',
                    'getMcmodSplash',
                    '()Lnet/minecraft/client/gui/components/SplashRenderer;',
                    ASMAPI.MethodType.STATIC
                );
                var areturnInsn = new InsnNode(Opcodes.ARETURN);
                methodNode.instructions.add(methodInsn);
                methodNode.instructions.add(areturnInsn);
                return methodNode;
            }
        }
    };
}