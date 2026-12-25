.class public final Ll2/f;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Lr1/c;

.field private b:Landroidx/lifecycle/K;

.field private final c:Z


# direct methods
.method public constructor <init>(Lr1/c;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-nez p1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iput-boolean v0, p0, Ll2/f;->c:Z

    iput-object p1, p0, Ll2/f;->a:Lr1/c;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, Ll2/f;->a:Lr1/c;

    return-void
.end method

.method public b()Z
    .locals 1

    iget-object v0, p0, Ll2/f;->b:Landroidx/lifecycle/K;

    if-nez v0, :cond_0

    iget-object v0, p0, Ll2/f;->a:Lr1/c;

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public c(Lr1/c;)V
    .locals 1

    iget-object v0, p0, Ll2/f;->b:Landroidx/lifecycle/K;

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iput-object p1, p0, Ll2/f;->a:Lr1/c;

    return-void
.end method
