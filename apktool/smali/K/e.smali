.class public final LK/e;
.super LK/C;
.source "SourceFile"


# static fields
.field public static final c:LK/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LK/e;

    const/4 v1, 0x2

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-direct {v0, v3, v1, v2}, LK/C;-><init>(III)V

    sput-object v0, LK/e;->c:LK/e;

    return-void
.end method


# virtual methods
.method public final a(LC/o;LI0/h;LJ/H0;LJ/t;)V
    .locals 4

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LC/o;->e(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LJ/c;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, LC/o;->e(I)Ljava/lang/Object;

    move-result-object p1

    instance-of v1, p1, LJ/B0;

    if-eqz v1, :cond_0

    move-object v1, p1

    check-cast v1, LJ/B0;

    iget-object v1, v1, LJ/B0;->a:LJ/A0;

    iget-object p4, p4, LJ/t;->c:Ljava/lang/Object;

    check-cast p4, Ljava/util/ArrayList;

    invoke-virtual {p4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    iget p4, p3, LJ/H0;->n:I

    if-nez p4, :cond_2

    iget p4, p3, LJ/H0;->i:I

    iget v1, p3, LJ/H0;->j:I

    invoke-virtual {p3, p2}, LJ/H0;->c(LJ/c;)I

    move-result p2

    iget-object v2, p3, LJ/H0;->b:[I

    add-int/lit8 v3, p2, 0x1

    invoke-virtual {p3, v3}, LJ/H0;->p(I)I

    move-result v3

    invoke-virtual {p3, v2, v3}, LJ/H0;->f([II)I

    move-result v2

    iput v2, p3, LJ/H0;->i:I

    iput v2, p3, LJ/H0;->j:I

    invoke-virtual {p3, v0, p2}, LJ/H0;->s(II)V

    if-lt p4, v2, :cond_1

    add-int/lit8 p4, p4, 0x1

    add-int/lit8 v1, v1, 0x1

    :cond_1
    iget-object p2, p3, LJ/H0;->c:[Ljava/lang/Object;

    aput-object p1, p2, v2

    iput p4, p3, LJ/H0;->i:I

    iput v1, p3, LJ/H0;->j:I

    return-void

    :cond_2
    const-string p1, "Can only append a slot if not current inserting"

    invoke-static {p1}, LJ/d;->y(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final c(I)Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    invoke-static {p1, v0}, Landroid/support/v4/media/session/b;->I(II)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string p1, "anchor"

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    invoke-static {p1, v0}, Landroid/support/v4/media/session/b;->I(II)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string p1, "value"

    goto :goto_0

    :cond_1
    invoke-super {p0, p1}, LK/C;->c(I)Ljava/lang/String;

    move-result-object p1

    :goto_0
    return-object p1
.end method
