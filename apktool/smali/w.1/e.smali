.class public final synthetic Lw/e;
.super LE2/j;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic l:Lw/i;

.field public final synthetic m:Lu0/Z;

.field public final synthetic n:LE2/m;


# direct methods
.method public constructor <init>(Lw/i;Lu0/Z;LD2/a;)V
    .locals 6

    iput-object p1, p0, Lw/e;->l:Lw/i;

    iput-object p2, p0, Lw/e;->m:Lu0/Z;

    check-cast p3, LE2/m;

    iput-object p3, p0, Lw/e;->n:LE2/m;

    const-class v2, LE2/k;

    const-string v3, "localRect"

    const/4 v1, 0x0

    const-string v4, "bringChildIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;"

    const/4 v5, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, LE2/j;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lw/e;->n:LE2/m;

    iget-object v1, p0, Lw/e;->m:Lu0/Z;

    iget-object v2, p0, Lw/e;->l:Lw/i;

    invoke-static {v2, v1, v0}, Lw/i;->I0(Lw/i;Lu0/Z;LD2/a;)Lb0/d;

    move-result-object v0

    return-object v0
.end method
