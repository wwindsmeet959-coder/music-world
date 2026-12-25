.class public final Lc0/s;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lc0/c;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lc0/c;

    invoke-direct {v0}, Lc0/c;-><init>()V

    iput-object v0, p0, Lc0/s;->a:Lc0/c;

    return-void
.end method


# virtual methods
.method public final a()Lc0/c;
    .locals 1

    iget-object v0, p0, Lc0/s;->a:Lc0/c;

    return-object v0
.end method
