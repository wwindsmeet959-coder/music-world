.class public final Lo3/g;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lk3/e;)V
    .locals 1

    const-string v0, "taskRunner"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object p1, p0, Lo3/g;->a:Ljava/lang/Object;

    .line 11
    sget-object p1, Lo3/i;->a:Lo3/h;

    iput-object p1, p0, Lo3/g;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lp/K;)V
    .locals 1

    .line 1
    sget-object v0, Lb0/d;->e:Lb0/d;

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lo3/g;->a:Ljava/lang/Object;

    .line 4
    iput-object v0, p0, Lo3/g;->b:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Lo3/g;->c:Ljava/lang/Object;

    .line 6
    iput-object p1, p0, Lo3/g;->d:Ljava/lang/Object;

    .line 7
    iput-object p1, p0, Lo3/g;->e:Ljava/lang/Object;

    .line 8
    iput-object p1, p0, Lo3/g;->f:Ljava/lang/Object;

    return-void
.end method

.method public static a(ILandroid/view/Menu;)V
    .locals 4

    invoke-static {p0}, Lo/j;->b(I)I

    move-result v0

    invoke-static {p0}, Lo/j;->b(I)I

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_3

    if-eq v1, v2, :cond_2

    const/4 v3, 0x2

    if-eq v1, v3, :cond_1

    const/4 v3, 0x3

    if-ne v1, v3, :cond_0

    const v1, 0x104000d

    goto :goto_0

    :cond_0
    new-instance p0, LB1/c;

    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    throw p0

    :cond_1
    const v1, 0x1040003

    goto :goto_0

    :cond_2
    const v1, 0x104000b

    goto :goto_0

    :cond_3
    const v1, 0x1040001

    :goto_0
    const/4 v3, 0x0

    invoke-static {p0}, Lo/j;->b(I)I

    move-result p0

    invoke-interface {p1, v3, v0, p0, v1}, Landroid/view/Menu;->add(IIII)Landroid/view/MenuItem;

    move-result-object p0

    invoke-interface {p0, v2}, Landroid/view/MenuItem;->setShowAsAction(I)V

    return-void
.end method

.method public static b(Landroid/view/Menu;ILD2/a;)V
    .locals 1

    if-eqz p2, :cond_0

    invoke-static {p1}, Lo/j;->b(I)I

    move-result v0

    invoke-interface {p0, v0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-static {p1, p0}, Lo3/g;->a(ILandroid/view/Menu;)V

    goto :goto_0

    :cond_0
    if-nez p2, :cond_1

    invoke-static {p1}, Lo/j;->b(I)I

    move-result p2

    invoke-interface {p0, p2}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object p2

    if-eqz p2, :cond_1

    invoke-static {p1}, Lo/j;->b(I)I

    move-result p1

    invoke-interface {p0, p1}, Landroid/view/Menu;->removeItem(I)V

    :cond_1
    :goto_0
    return-void
.end method
