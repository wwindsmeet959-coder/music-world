.class public final Ld1/N;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:Ld1/N;


# instance fields
.field public final a:Ld1/K;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    sget-object v0, Ld1/J;->q:Ld1/N;

    sput-object v0, Ld1/N;->b:Ld1/N;

    goto :goto_0

    :cond_0
    sget-object v0, Ld1/K;->b:Ld1/N;

    sput-object v0, Ld1/N;->b:Ld1/N;

    :goto_0
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    new-instance v0, Ld1/K;

    invoke-direct {v0, p0}, Ld1/K;-><init>(Ld1/N;)V

    iput-object v0, p0, Ld1/N;->a:Ld1/K;

    return-void
.end method

.method public constructor <init>(Landroid/view/WindowInsets;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    .line 3
    new-instance v0, Ld1/J;

    invoke-direct {v0, p0, p1}, Ld1/J;-><init>(Ld1/N;Landroid/view/WindowInsets;)V

    iput-object v0, p0, Ld1/N;->a:Ld1/K;

    goto :goto_0

    :cond_0
    const/16 v1, 0x1d

    if-lt v0, v1, :cond_1

    .line 4
    new-instance v0, Ld1/I;

    invoke-direct {v0, p0, p1}, Ld1/I;-><init>(Ld1/N;Landroid/view/WindowInsets;)V

    iput-object v0, p0, Ld1/N;->a:Ld1/K;

    goto :goto_0

    :cond_1
    const/16 v1, 0x1c

    if-lt v0, v1, :cond_2

    .line 5
    new-instance v0, Ld1/H;

    invoke-direct {v0, p0, p1}, Ld1/H;-><init>(Ld1/N;Landroid/view/WindowInsets;)V

    iput-object v0, p0, Ld1/N;->a:Ld1/K;

    goto :goto_0

    .line 6
    :cond_2
    new-instance v0, Ld1/G;

    invoke-direct {v0, p0, p1}, Ld1/G;-><init>(Ld1/N;Landroid/view/WindowInsets;)V

    iput-object v0, p0, Ld1/N;->a:Ld1/K;

    :goto_0
    return-void
.end method

.method public static b(Landroid/view/View;Landroid/view/WindowInsets;)Ld1/N;
    .locals 2

    new-instance v0, Ld1/N;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-direct {v0, p1}, Ld1/N;-><init>(Landroid/view/WindowInsets;)V

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result p1

    if-eqz p1, :cond_0

    sget p1, Ld1/p;->a:I

    invoke-static {p0}, Ld1/l;->a(Landroid/view/View;)Ld1/N;

    move-result-object p1

    iget-object v1, v0, Ld1/N;->a:Ld1/K;

    invoke-virtual {v1, p1}, Ld1/K;->q(Ld1/N;)V

    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object p0

    invoke-virtual {v1, p0}, Ld1/K;->d(Landroid/view/View;)V

    :cond_0
    return-object v0
.end method


# virtual methods
.method public final a()Landroid/view/WindowInsets;
    .locals 2

    iget-object v0, p0, Ld1/N;->a:Ld1/K;

    instance-of v1, v0, Ld1/F;

    if-eqz v1, :cond_0

    check-cast v0, Ld1/F;

    iget-object v0, v0, Ld1/F;->c:Landroid/view/WindowInsets;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    if-ne p0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    instance-of v0, p1, Ld1/N;

    if-nez v0, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    check-cast p1, Ld1/N;

    iget-object p1, p1, Ld1/N;->a:Ld1/K;

    iget-object v0, p0, Ld1/N;->a:Ld1/K;

    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, Ld1/N;->a:Ld1/K;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ld1/K;->hashCode()I

    move-result v0

    :goto_0
    return v0
.end method
