.class public final LS1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/e;


# instance fields
.field public final synthetic d:LQ2/h;


# direct methods
.method public constructor <init>(LQ2/h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LS1/c;->d:LQ2/h;

    return-void
.end method


# virtual methods
.method public final i(Landroidx/lifecycle/t;)V
    .locals 1

    sget-object p1, Lq2/y;->a:Lq2/y;

    iget-object v0, p0, LS1/c;->d:LQ2/h;

    invoke-virtual {v0, p1}, LQ2/h;->resumeWith(Ljava/lang/Object;)V

    return-void
.end method
