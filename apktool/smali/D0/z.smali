.class public final LD0/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LS/n;


# instance fields
.field public final synthetic d:LE2/m;

.field public final synthetic e:LE2/m;


# direct methods
.method public constructor <init>(LD2/e;LD2/c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    check-cast p1, LE2/m;

    iput-object p1, p0, LD0/z;->d:LE2/m;

    check-cast p2, LE2/m;

    iput-object p2, p0, LD0/z;->e:LE2/m;

    return-void
.end method


# virtual methods
.method public final c(LS/b;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LD0/z;->d:LE2/m;

    invoke-interface {v0, p1, p2}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
