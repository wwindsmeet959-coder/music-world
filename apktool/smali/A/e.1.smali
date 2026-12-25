.class public final synthetic LA/e;
.super LE2/j;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic l:LA/C;


# direct methods
.method public constructor <init>(LA/C;)V
    .locals 6

    iput-object p1, p0, LA/e;->l:LA/C;

    const-class v2, LE2/k;

    const-string v3, "localToScreen"

    const/4 v1, 0x1

    const-string v4, "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V"

    const/4 v5, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, LE2/j;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Lc0/D;

    iget-object p1, p1, Lc0/D;->a:[F

    iget-object v0, p0, LA/e;->l:LA/C;

    iget-object v0, v0, LA/C;->t:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls0/r;

    if-eqz v0, :cond_2

    invoke-interface {v0}, Ls0/r;->U()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-interface {v0, p1}, Ls0/r;->V([F)V

    :cond_2
    :goto_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
