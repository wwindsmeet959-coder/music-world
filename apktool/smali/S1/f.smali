.class public final LS1/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final d:Ll3/h;

.field public final e:LQ2/h;


# direct methods
.method public constructor <init>(Ll3/h;LQ2/h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LS1/f;->d:Ll3/h;

    iput-object p2, p0, LS1/f;->e:LQ2/h;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/lang/Throwable;

    :try_start_0
    iget-object p1, p0, LS1/f;->d:Ll3/h;

    invoke-virtual {p1}, Ll3/h;->d()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
