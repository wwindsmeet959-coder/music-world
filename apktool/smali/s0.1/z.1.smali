.class public final Ls0/z;
.super Lu0/B;
.source "SourceFile"


# instance fields
.field public final synthetic b:Ls0/D;

.field public final synthetic c:LD2/e;


# direct methods
.method public constructor <init>(Ls0/D;LD2/e;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Ls0/z;->b:Ls0/D;

    iput-object p2, p0, Ls0/z;->c:LD2/e;

    invoke-direct {p0, p3}, Lu0/B;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final e(Ls0/J;Ljava/util/List;J)Ls0/I;
    .locals 6

    iget-object v2, p0, Ls0/z;->b:Ls0/D;

    invoke-interface {p1}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object p2

    iget-object v0, v2, Ls0/D;->k:Ls0/x;

    iput-object p2, v0, Ls0/x;->d:LP0/k;

    invoke-interface {p1}, LP0/b;->a()F

    move-result p2

    iput p2, v0, Ls0/x;->e:F

    invoke-interface {p1}, LP0/b;->p()F

    move-result p2

    iput p2, v0, Ls0/x;->f:F

    invoke-interface {p1}, Ls0/o;->w()Z

    move-result p1

    iget-object p2, p0, Ls0/z;->c:LD2/e;

    const/4 v1, 0x0

    if-nez p1, :cond_0

    iget-object p1, v2, Ls0/D;->d:Lu0/D;

    iget-object p1, p1, Lu0/D;->f:Lu0/D;

    if-eqz p1, :cond_0

    iput v1, v2, Ls0/D;->h:I

    new-instance p1, LP0/a;

    invoke-direct {p1, p3, p4}, LP0/a;-><init>(J)V

    iget-object p3, v2, Ls0/D;->l:Ls0/v;

    invoke-interface {p2, p3, p1}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v4, p1

    check-cast v4, Ls0/I;

    iget v3, v2, Ls0/D;->h:I

    new-instance p1, Ls0/y;

    const/4 v5, 0x0

    move-object v0, p1

    move-object v1, v4

    invoke-direct/range {v0 .. v5}, Ls0/y;-><init>(Ls0/I;Ls0/D;ILs0/I;I)V

    return-object p1

    :cond_0
    iput v1, v2, Ls0/D;->g:I

    new-instance p1, LP0/a;

    invoke-direct {p1, p3, p4}, LP0/a;-><init>(J)V

    invoke-interface {p2, v0, p1}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v4, p1

    check-cast v4, Ls0/I;

    iget v3, v2, Ls0/D;->g:I

    new-instance p1, Ls0/y;

    const/4 v5, 0x1

    move-object v0, p1

    move-object v1, v4

    invoke-direct/range {v0 .. v5}, Ls0/y;-><init>(Ls0/I;Ls0/D;ILs0/I;I)V

    return-object p1
.end method
