.class public abstract Ls0/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ls0/n;

.field public static final b:Ls0/n;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ls0/n;

    sget-object v1, Ls0/a;->l:Ls0/a;

    invoke-direct {v0, v1}, Ls0/n;-><init>(LD2/e;)V

    sput-object v0, Ls0/c;->a:Ls0/n;

    new-instance v0, Ls0/n;

    sget-object v1, Ls0/b;->l:Ls0/b;

    invoke-direct {v0, v1}, Ls0/n;-><init>(LD2/e;)V

    sput-object v0, Ls0/c;->b:Ls0/n;

    return-void
.end method
