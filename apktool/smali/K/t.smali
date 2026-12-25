.class public final LK/t;
.super LK/C;
.source "SourceFile"


# static fields
.field public static final c:LK/t;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LK/t;

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v1}, LK/C;-><init>(III)V

    sput-object v0, LK/t;->c:LK/t;

    return-void
.end method


# virtual methods
.method public final a(LC/o;LI0/h;LJ/H0;LJ/t;)V
    .locals 0

    const/4 p3, 0x0

    invoke-virtual {p1, p3}, LC/o;->d(I)I

    move-result p3

    const/4 p4, 0x1

    invoke-virtual {p1, p4}, LC/o;->d(I)I

    move-result p1

    iget-object p2, p2, LI0/h;->g:Ljava/lang/Object;

    check-cast p2, Lu0/D;

    invoke-virtual {p2, p3, p1}, Lu0/D;->M(II)V

    return-void
.end method

.method public final b(I)Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    invoke-static {p1, v0}, La/a;->g0(II)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string p1, "removeIndex"

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    invoke-static {p1, v0}, La/a;->g0(II)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string p1, "count"

    goto :goto_0

    :cond_1
    invoke-super {p0, p1}, LK/C;->b(I)Ljava/lang/String;

    move-result-object p1

    :goto_0
    return-object p1
.end method
