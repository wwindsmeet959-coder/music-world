.class public final LF1/k;
.super Lu2/a;
.source "SourceFile"

# interfaces
.implements LQ2/u;


# instance fields
.field public final synthetic e:LF1/l;


# direct methods
.method public constructor <init>(LF1/l;)V
    .locals 1

    sget-object v0, LQ2/t;->d:LQ2/t;

    iput-object p1, p0, LF1/k;->e:LF1/l;

    invoke-direct {p0, v0}, Lu2/a;-><init>(Lu2/h;)V

    return-void
.end method


# virtual methods
.method public final G(Ljava/lang/Throwable;Lu2/i;)V
    .locals 0

    iget-object p1, p0, LF1/k;->e:LF1/l;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method
