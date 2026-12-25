.class public final LT1/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le/b;


# instance fields
.field public final synthetic a:Lcom/ar/music/app/MainActivity;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/MainActivity;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LT1/o;->a:Lcom/ar/music/app/MainActivity;

    return-void
.end method


# virtual methods
.method public final a(Lc/l;)V
    .locals 1

    iget-object p1, p0, LT1/o;->a:Lcom/ar/music/app/MainActivity;

    iget-boolean v0, p1, Lcom/ar/music/app/MainActivity;->z:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p1, Lcom/ar/music/app/MainActivity;->z:Z

    invoke-virtual {p1}, Lcom/ar/music/app/MainActivity;->generatedComponent()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LT1/r;

    invoke-static {p1}, Ln2/d;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ar/music/app/MainActivity;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_0
    return-void
.end method
