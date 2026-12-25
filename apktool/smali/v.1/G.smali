.class public final Lv/G;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lv/J;


# direct methods
.method public synthetic constructor <init>(Lv/J;I)V
    .locals 0

    iput p2, p0, Lv/G;->e:I

    iput-object p1, p0, Lv/G;->f:Lv/J;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 5

    iget v0, p0, Lv/G;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lv/G;->f:Lv/J;

    iget-object v0, v0, Lv/J;->r:Lu/d;

    iget-object v0, v0, Lu/d;->a:Lu/w;

    iget-object v1, v0, Lu/w;->d:LF/F;

    iget-object v1, v1, LF/F;->b:Ljava/lang/Object;

    check-cast v1, LJ/g0;

    invoke-virtual {v1}, LJ/g0;->f()I

    move-result v1

    iget-object v2, v0, Lu/w;->d:LF/F;

    iget-object v2, v2, LF/F;->c:Ljava/lang/Object;

    check-cast v2, LJ/g0;

    invoke-virtual {v2}, LJ/g0;->f()I

    move-result v2

    invoke-virtual {v0}, Lu/w;->d()Z

    move-result v0

    if-eqz v0, :cond_0

    mul-int/lit16 v1, v1, 0x1f4

    add-int/2addr v1, v2

    int-to-float v0, v1

    const/16 v1, 0x64

    int-to-float v1, v1

    add-float/2addr v0, v1

    goto :goto_0

    :cond_0
    mul-int/lit16 v1, v1, 0x1f4

    add-int/2addr v1, v2

    int-to-float v0, v1

    :goto_0
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lv/G;->f:Lv/J;

    iget-object v0, v0, Lv/J;->r:Lu/d;

    iget-object v0, v0, Lu/d;->a:Lu/w;

    iget-object v1, v0, Lu/w;->d:LF/F;

    iget-object v1, v1, LF/F;->b:Ljava/lang/Object;

    check-cast v1, LJ/g0;

    invoke-virtual {v1}, LJ/g0;->f()I

    move-result v1

    iget-object v0, v0, Lu/w;->d:LF/F;

    iget-object v0, v0, LF/F;->c:Ljava/lang/Object;

    check-cast v0, LJ/g0;

    invoke-virtual {v0}, LJ/g0;->f()I

    move-result v0

    mul-int/lit16 v1, v1, 0x1f4

    add-int/2addr v1, v0

    int-to-float v0, v1

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, Lv/G;->f:Lv/J;

    iget-object v1, v0, Lv/J;->r:Lu/d;

    iget-object v1, v1, Lu/d;->a:Lu/w;

    invoke-virtual {v1}, Lu/w;->g()Lu/o;

    move-result-object v2

    iget-object v2, v2, Lu/o;->n:Lr/T;

    sget-object v3, Lr/T;->d:Lr/T;

    if-ne v2, v3, :cond_1

    invoke-virtual {v1}, Lu/w;->g()Lu/o;

    move-result-object v1

    iget-object v1, v1, Lu/o;->q:Ls0/I;

    invoke-interface {v1}, Ls0/I;->k()I

    move-result v2

    invoke-interface {v1}, Ls0/I;->d()I

    move-result v1

    invoke-static {v2, v1}, Lp3/d;->f(II)J

    move-result-wide v1

    const-wide v3, 0xffffffffL

    and-long/2addr v1, v3

    :goto_1
    long-to-int v1, v1

    goto :goto_2

    :cond_1
    invoke-virtual {v1}, Lu/w;->g()Lu/o;

    move-result-object v1

    iget-object v1, v1, Lu/o;->q:Ls0/I;

    invoke-interface {v1}, Ls0/I;->k()I

    move-result v2

    invoke-interface {v1}, Ls0/I;->d()I

    move-result v1

    invoke-static {v2, v1}, Lp3/d;->f(II)J

    move-result-wide v1

    const/16 v3, 0x20

    shr-long/2addr v1, v3

    goto :goto_1

    :goto_2
    iget-object v0, v0, Lv/J;->r:Lu/d;

    iget-object v0, v0, Lu/d;->a:Lu/w;

    invoke-virtual {v0}, Lu/w;->g()Lu/o;

    move-result-object v2

    iget v2, v2, Lu/o;->k:I

    neg-int v2, v2

    invoke-virtual {v0}, Lu/w;->g()Lu/o;

    move-result-object v0

    iget v0, v0, Lu/o;->o:I

    add-int/2addr v2, v0

    sub-int/2addr v1, v2

    int-to-float v0, v1

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
