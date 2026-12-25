.class public final synthetic Lk2/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field public final synthetic d:Lk2/e;


# direct methods
.method public synthetic constructor <init>(Lk2/e;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lk2/d;->d:Lk2/e;

    return-void
.end method


# virtual methods
.method public final close()V
    .locals 1

    iget-object v0, p0, Lk2/d;->d:Lk2/e;

    invoke-virtual {v0}, Lk2/e;->a()V

    return-void
.end method
