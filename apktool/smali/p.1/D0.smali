.class public final Lp/D0;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(IIILjava/lang/Object;)V
    .locals 0

    iput p3, p0, Lp/D0;->e:I

    iput-object p4, p0, Lp/D0;->f:Ljava/lang/Object;

    iput p1, p0, Lp/D0;->g:I

    iput p2, p0, Lp/D0;->h:I

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    iget v0, p0, Lp/D0;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LD0/q;

    iget-object v0, p1, LD0/q;->a:LD0/b;

    iget v1, p0, Lp/D0;->g:I

    invoke-virtual {p1, v1}, LD0/q;->b(I)I

    move-result v1

    iget v2, p0, Lp/D0;->h:I

    invoke-virtual {p1, v2}, LD0/q;->b(I)I

    move-result v2

    iget-object v3, v0, LD0/b;->e:Ljava/lang/CharSequence;

    if-ltz v1, :cond_1

    if-gt v1, v2, :cond_1

    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    move-result v4

    if-gt v2, v4, :cond_1

    new-instance v3, Landroid/graphics/Path;

    invoke-direct {v3}, Landroid/graphics/Path;-><init>()V

    iget-object v0, v0, LD0/b;->d:LE0/A;

    iget-object v4, v0, LE0/A;->f:Landroid/text/Layout;

    invoke-virtual {v4, v1, v2, v3}, Landroid/text/Layout;->getSelectionPath(IILandroid/graphics/Path;)V

    const/4 v1, 0x0

    iget v0, v0, LE0/A;->h:I

    if-eqz v0, :cond_0

    invoke-virtual {v3}, Landroid/graphics/Path;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_0

    int-to-float v0, v0

    invoke-virtual {v3, v1, v0}, Landroid/graphics/Path;->offset(FF)V

    :cond_0
    iget p1, p1, LD0/q;->f:F

    invoke-static {v1, p1}, La/a;->P(FF)J

    move-result-wide v0

    new-instance p1, Landroid/graphics/Matrix;

    invoke-direct {p1}, Landroid/graphics/Matrix;-><init>()V

    invoke-static {v0, v1}, Lb0/c;->d(J)F

    move-result v2

    invoke-static {v0, v1}, Lb0/c;->e(J)F

    move-result v0

    invoke-virtual {p1, v2, v0}, Landroid/graphics/Matrix;->setTranslate(FF)V

    invoke-virtual {v3, p1}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    iget-object p1, p0, Lp/D0;->f:Ljava/lang/Object;

    check-cast p1, Lc0/i;

    const-wide/16 v0, 0x0

    invoke-static {v0, v1}, Lb0/c;->d(J)F

    move-result v2

    invoke-static {v0, v1}, Lb0/c;->e(J)F

    move-result v0

    iget-object p1, p1, Lc0/i;->a:Landroid/graphics/Path;

    invoke-virtual {p1, v3, v2, v0}, Landroid/graphics/Path;->addPath(Landroid/graphics/Path;FF)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "start("

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ") or end("

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ") is out of range [0.."

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    move-result v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "], or start > end!"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    check-cast p1, Ls0/P;

    iget v0, p0, Lp/D0;->g:I

    neg-int v0, v0

    iget v1, p0, Lp/D0;->h:I

    neg-int v1, v1

    iget-object v2, p0, Lp/D0;->f:Ljava/lang/Object;

    check-cast v2, Ls0/Q;

    invoke-static {p1, v2, v0, v1}, Ls0/P;->d(Ls0/P;Ls0/Q;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    check-cast p1, Ls0/P;

    iget-object v0, p0, Lp/D0;->f:Ljava/lang/Object;

    check-cast v0, Ls0/Q;

    iget v1, p0, Lp/D0;->g:I

    iget v2, p0, Lp/D0;->h:I

    invoke-static {p1, v0, v1, v2}, Ls0/P;->d(Ls0/P;Ls0/Q;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    check-cast p1, Ls0/P;

    iget-object v0, p0, Lp/D0;->f:Ljava/lang/Object;

    check-cast v0, Ls0/Q;

    iget v1, p0, Lp/D0;->g:I

    iget v2, p0, Lp/D0;->h:I

    invoke-static {p1, v0, v1, v2}, Ls0/P;->g(Ls0/P;Ls0/Q;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
