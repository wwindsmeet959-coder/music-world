.class public final LK/A;
.super LK/C;
.source "SourceFile"


# static fields
.field public static final c:LK/A;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LK/A;

    const/4 v1, 0x0

    const/4 v2, 0x2

    const/4 v3, 0x1

    invoke-direct {v0, v3, v1, v2}, LK/C;-><init>(III)V

    sput-object v0, LK/A;->c:LK/A;

    return-void
.end method


# virtual methods
.method public final a(LC/o;LI0/h;LJ/H0;LJ/t;)V
    .locals 0

    const/4 p3, 0x0

    invoke-virtual {p1, p3}, LC/o;->d(I)I

    move-result p1

    :goto_0
    if-ge p3, p1, :cond_0

    invoke-virtual {p2}, LI0/h;->B()V

    add-int/lit8 p3, p3, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final b(I)Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    invoke-static {p1, v0}, La/a;->g0(II)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string p1, "count"

    goto :goto_0

    :cond_0
    invoke-super {p0, p1}, LK/C;->b(I)Ljava/lang/String;

    move-result-object p1

    :goto_0
    return-object p1
.end method
