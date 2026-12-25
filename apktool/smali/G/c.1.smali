.class public final LG/c;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LJ/c0;


# direct methods
.method public synthetic constructor <init>(LJ/c0;I)V
    .locals 0

    iput p2, p0, LG/c;->e:I

    iput-object p1, p0, LG/c;->f:LJ/c0;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, Lq2/y;->a:Lq2/y;

    iget-object v1, p0, LG/c;->f:LJ/c0;

    const/4 v2, 0x2

    iget v3, p0, LG/c;->e:I

    packed-switch v3, :pswitch_data_0

    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    if-ne p2, v2, :cond_1

    invoke-virtual {p1}, LJ/p;->C()Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, LJ/p;->Q()V

    goto :goto_1

    :cond_1
    :goto_0
    sget-object p2, LS0/k;->a:LJ/z;

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LD2/e;

    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {p2, p1, v1}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_1
    return-object v0

    :pswitch_0
    check-cast p1, LP0/i;

    check-cast p2, LP0/i;

    sget v3, LG/y;->a:F

    iget v3, p2, LP0/i;->a:I

    iget v4, p1, LP0/i;->c:I

    const/high16 v5, 0x3f800000    # 1.0f

    const/4 v6, 0x0

    if-lt v3, v4, :cond_2

    :goto_2
    move v3, v6

    goto :goto_3

    :cond_2
    iget v4, p2, LP0/i;->c:I

    iget v7, p1, LP0/i;->a:I

    if-gt v4, v7, :cond_3

    move v3, v5

    goto :goto_3

    :cond_3
    sub-int v8, v4, v3

    if-nez v8, :cond_4

    goto :goto_2

    :cond_4
    invoke-static {v7, v3}, Ljava/lang/Math;->max(II)I

    move-result v7

    iget v8, p1, LP0/i;->c:I

    invoke-static {v8, v4}, Ljava/lang/Math;->min(II)I

    move-result v8

    add-int/2addr v8, v7

    div-int/2addr v8, v2

    sub-int/2addr v8, v3

    int-to-float v3, v8

    iget v7, p2, LP0/i;->a:I

    sub-int/2addr v4, v7

    int-to-float v4, v4

    div-float/2addr v3, v4

    :goto_3
    iget v4, p2, LP0/i;->b:I

    iget v7, p1, LP0/i;->d:I

    if-lt v4, v7, :cond_5

    :goto_4
    move v5, v6

    goto :goto_5

    :cond_5
    iget v8, p2, LP0/i;->d:I

    iget p1, p1, LP0/i;->b:I

    if-gt v8, p1, :cond_6

    goto :goto_5

    :cond_6
    invoke-virtual {p2}, LP0/i;->a()I

    move-result v5

    if-nez v5, :cond_7

    goto :goto_4

    :cond_7
    invoke-static {p1, v4}, Ljava/lang/Math;->max(II)I

    move-result p1

    invoke-static {v7, v8}, Ljava/lang/Math;->min(II)I

    move-result v5

    add-int/2addr v5, p1

    div-int/2addr v5, v2

    sub-int/2addr v5, v4

    int-to-float p1, v5

    invoke-virtual {p2}, LP0/i;->a()I

    move-result p2

    int-to-float p2, p2

    div-float v5, p1, p2

    :goto_5
    invoke-static {v3, v5}, Lc0/p;->i(FF)J

    move-result-wide p1

    new-instance v2, Lc0/U;

    invoke-direct {v2, p1, p2}, Lc0/U;-><init>(J)V

    invoke-interface {v1, v2}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
