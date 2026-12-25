.class public final Lu0/U;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:LV/p;

.field public b:I

.field public c:LL/d;

.field public d:LL/d;

.field public e:Z

.field public final synthetic f:LJ/t;


# direct methods
.method public constructor <init>(LJ/t;LV/p;ILL/d;LL/d;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lu0/U;->f:LJ/t;

    iput-object p2, p0, Lu0/U;->a:LV/p;

    iput p3, p0, Lu0/U;->b:I

    iput-object p4, p0, Lu0/U;->c:LL/d;

    iput-object p5, p0, Lu0/U;->d:LL/d;

    iput-boolean p6, p0, Lu0/U;->e:Z

    return-void
.end method


# virtual methods
.method public final a(II)Z
    .locals 2

    iget-object v0, p0, Lu0/U;->c:LL/d;

    iget v1, p0, Lu0/U;->b:I

    add-int/2addr p1, v1

    iget-object v0, v0, LL/d;->d:[Ljava/lang/Object;

    aget-object p1, v0, p1

    check-cast p1, LV/o;

    iget-object v0, p0, Lu0/U;->d:LL/d;

    add-int/2addr v1, p2

    iget-object p2, v0, LL/d;->d:[Ljava/lang/Object;

    aget-object p2, p2, v1

    check-cast p2, LV/o;

    sget-object v0, Lu0/W;->a:Lu0/V;

    invoke-static {p1, p2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p1, p2}, LV/a;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    :goto_0
    const/4 p1, 0x1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    return p1
.end method
