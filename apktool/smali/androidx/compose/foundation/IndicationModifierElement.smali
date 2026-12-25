.class final Landroidx/compose/foundation/IndicationModifierElement;
.super Lu0/S;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lu0/S;"
    }
.end annotation


# instance fields
.field public final a:Ls/i;

.field public final b:Lp/e0;


# direct methods
.method public constructor <init>(Ls/i;Lp/e0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/IndicationModifierElement;->a:Ls/i;

    iput-object p2, p0, Landroidx/compose/foundation/IndicationModifierElement;->b:Lp/e0;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Landroidx/compose/foundation/IndicationModifierElement;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Landroidx/compose/foundation/IndicationModifierElement;

    iget-object v1, p1, Landroidx/compose/foundation/IndicationModifierElement;->a:Ls/i;

    iget-object v3, p0, Landroidx/compose/foundation/IndicationModifierElement;->a:Ls/i;

    invoke-static {v3, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Landroidx/compose/foundation/IndicationModifierElement;->b:Lp/e0;

    iget-object p1, p1, Landroidx/compose/foundation/IndicationModifierElement;->b:Lp/e0;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public final f()LV/p;
    .locals 3

    new-instance v0, Lp/d0;

    iget-object v1, p0, Landroidx/compose/foundation/IndicationModifierElement;->b:Lp/e0;

    iget-object v2, p0, Landroidx/compose/foundation/IndicationModifierElement;->a:Ls/i;

    invoke-interface {v1, v2}, Lp/e0;->b(Ls/i;)Lu0/m;

    move-result-object v1

    invoke-direct {v0}, Lu0/n;-><init>()V

    iput-object v1, v0, Lp/d0;->s:Lu0/m;

    invoke-virtual {v0, v1}, Lu0/n;->I0(Lu0/m;)V

    return-object v0
.end method

.method public final g(LV/p;)V
    .locals 2

    check-cast p1, Lp/d0;

    iget-object v0, p0, Landroidx/compose/foundation/IndicationModifierElement;->b:Lp/e0;

    iget-object v1, p0, Landroidx/compose/foundation/IndicationModifierElement;->a:Ls/i;

    invoke-interface {v0, v1}, Lp/e0;->b(Ls/i;)Lu0/m;

    move-result-object v0

    iget-object v1, p1, Lp/d0;->s:Lu0/m;

    invoke-virtual {p1, v1}, Lu0/n;->J0(Lu0/m;)V

    iput-object v0, p1, Lp/d0;->s:Lu0/m;

    invoke-virtual {p1, v0}, Lu0/n;->I0(Lu0/m;)V

    return-void
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, Landroidx/compose/foundation/IndicationModifierElement;->a:Ls/i;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Landroidx/compose/foundation/IndicationModifierElement;->b:Lp/e0;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method
