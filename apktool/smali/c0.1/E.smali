.class public final Lc0/E;
.super Lc0/H;
.source "SourceFile"


# instance fields
.field public final a:Lc0/i;


# direct methods
.method public constructor <init>(Lc0/i;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc0/E;->a:Lc0/i;

    return-void
.end method


# virtual methods
.method public final a()Lb0/d;
    .locals 1

    iget-object v0, p0, Lc0/E;->a:Lc0/i;

    invoke-virtual {v0}, Lc0/i;->e()Lb0/d;

    move-result-object v0

    return-object v0
.end method
